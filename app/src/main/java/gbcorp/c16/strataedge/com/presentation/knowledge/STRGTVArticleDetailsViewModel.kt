package gbcorp.c16.strataedge.com.presentation.knowledge

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class STRGTVArticleDetailsUiState(
    val isLoading: Boolean = true,
    val article: TVArticle? = null
)

@HiltViewModel
class STRGTVArticleDetailsViewModel @Inject constructor(
    private val repository: TVRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val articleId: String = checkNotNull(savedStateHandle["articleId"])

    private val _uiState = MutableStateFlow(STRGTVArticleDetailsUiState())
    val uiState: StateFlow<STRGTVArticleDetailsUiState> = _uiState.asStateFlow()

    init {
        loadArticle()
    }

    private fun loadArticle() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val article = repository.getArticleById(articleId)
            _uiState.update { it.copy(isLoading = false, article = article) }
        }
    }
}

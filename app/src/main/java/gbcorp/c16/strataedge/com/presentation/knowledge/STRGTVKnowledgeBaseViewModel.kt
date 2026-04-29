package gbcorp.c16.strataedge.com.presentation.knowledge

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

data class STRGTVKnowledgeBaseUiState(
    val isLoading: Boolean = true,
    val articles: List<TVArticle> = emptyList()
)

@HiltViewModel
class STRGTVKnowledgeBaseViewModel @Inject constructor(
    private val repository: TVRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(STRGTVKnowledgeBaseUiState())
    val uiState: StateFlow<STRGTVKnowledgeBaseUiState> = _uiState.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val articles = repository.getArticles().sortedByDescending { it.publishedAt }
            _uiState.update { it.copy(isLoading = false, articles = articles) }
        }
    }
}

package gbcorp.c16.strataedge.com.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.model.STRGTVService
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class STRGTVHomeUiState(
    val isLoading: Boolean = true,
    val popularServices: List<STRGTVService> = emptyList(),
    val latestArticles: List<TVArticle> = emptyList()
)

@HiltViewModel
class STRGTVHomeViewModel @Inject constructor(
    private val repository: TVRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(STRGTVHomeUiState())
    val uiState: StateFlow<STRGTVHomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            val services = repository.getServices()
            val articles = repository.getArticles()
            
            _uiState.update { state ->
                state.copy(
                    isLoading = false,
                    popularServices = services.filter { it.isPopular }.take(4),
                    latestArticles = articles.sortedByDescending { it.publishedAt }.take(3)
                )
            }
        }
    }
}

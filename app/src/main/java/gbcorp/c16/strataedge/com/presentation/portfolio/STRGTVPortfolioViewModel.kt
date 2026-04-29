package gbcorp.c16.strataedge.com.presentation.portfolio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.TVCase
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class STRGTVPortfolioUiState(
    val isLoading: Boolean = true,
    val allCases: List<TVCase> = emptyList(),
    val filteredCases: List<TVCase> = emptyList(),
    val projectTypes: List<String> = emptyList(),
    val selectedProjectType: String? = null
)

@HiltViewModel
class STRGTVPortfolioViewModel @Inject constructor(
    private val repository: TVRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(STRGTVPortfolioUiState())
    val uiState: StateFlow<STRGTVPortfolioUiState> = _uiState.asStateFlow()

    init {
        loadCases()
    }

    private fun loadCases() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val cases = repository.getCases()
            val projectTypes = cases.map { it.category }.distinct()
            
            _uiState.update { 
                it.copy(
                    isLoading = false,
                    allCases = cases,
                    filteredCases = cases,
                    projectTypes = listOf("All") + projectTypes,
                    selectedProjectType = "All"
                )
            }
        }
    }

    fun selectProjectType(type: String) {
        _uiState.update { state ->
            val filtered = if (type == "All") {
                state.allCases
            } else {
                state.allCases.filter { it.category == type }
            }
            state.copy(selectedProjectType = type, filteredCases = filtered)
        }
    }
}

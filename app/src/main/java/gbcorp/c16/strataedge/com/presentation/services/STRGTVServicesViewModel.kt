package gbcorp.c16.strataedge.com.presentation.services

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.STRGTVService
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class STRGTVServicesUiState(
    val isLoading: Boolean = true,
    val allServices: List<STRGTVService> = emptyList(),
    val filteredServices: List<STRGTVService> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null
)

@HiltViewModel
class STRGTVServicesViewModel @Inject constructor(
    private val repository: TVRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(STRGTVServicesUiState())
    val uiState: StateFlow<STRGTVServicesUiState> = _uiState.asStateFlow()

    init {
        loadServices()
    }

    private fun loadServices() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val services = repository.getServices()
            val categories = services.map { it.category }.distinct()
            
            _uiState.update { 
                it.copy(
                    isLoading = false,
                    allServices = services,
                    filteredServices = services,
                    categories = listOf("All") + categories,
                    selectedCategory = "All"
                )
            }
        }
    }

    fun selectCategory(category: String) {
        _uiState.update { state ->
            val filtered = if (category == "All") {
                state.allServices
            } else {
                state.allServices.filter { it.category == category }
            }
            state.copy(selectedCategory = category, filteredServices = filtered)
        }
    }
}

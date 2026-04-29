package gbcorp.c16.strataedge.com.presentation.services

import androidx.lifecycle.SavedStateHandle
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

data class STRGTVServiceDetailsUiState(
    val isLoading: Boolean = true,
    val service: STRGTVService? = null
)

@HiltViewModel
class STRGTVServiceDetailsViewModel @Inject constructor(
    private val repository: TVRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val serviceId: String = checkNotNull(savedStateHandle["serviceId"])

    private val _uiState = MutableStateFlow(STRGTVServiceDetailsUiState())
    val uiState: StateFlow<STRGTVServiceDetailsUiState> = _uiState.asStateFlow()

    init {
        loadServiceDetails()
    }

    private fun loadServiceDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val service = repository.getServiceById(serviceId)
            _uiState.update { it.copy(isLoading = false, service = service) }
        }
    }
}

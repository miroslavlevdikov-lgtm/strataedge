package gbcorp.c16.strataedge.com.presentation.portfolio

import androidx.lifecycle.SavedStateHandle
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

data class STRGTVCaseDetailsUiState(
    val isLoading: Boolean = true,
    val tvCase: TVCase? = null
)

@HiltViewModel
class STRGTVCaseDetailsViewModel @Inject constructor(
    private val repository: TVRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val caseId: String = checkNotNull(savedStateHandle["caseId"])

    private val _uiState = MutableStateFlow(STRGTVCaseDetailsUiState())
    val uiState: StateFlow<STRGTVCaseDetailsUiState> = _uiState.asStateFlow()

    init {
        loadCaseDetails()
    }

    private fun loadCaseDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val tvCase = repository.getCaseById(caseId)
            _uiState.update { it.copy(isLoading = false, tvCase = tvCase) }
        }
    }
}

package gbcorp.c16.strataedge.com.presentation.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.STRG
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class STRGsHistoryUiState(
    val bookings: List<STRG> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class STRGsHistoryViewModel @Inject constructor(
    repository: TVRepository
) : ViewModel() {

    val uiState: StateFlow<STRGsHistoryUiState> = repository.getBookings()
        .map { STRGsHistoryUiState(bookings = it, isLoading = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = STRGsHistoryUiState(isLoading = true)
        )
}

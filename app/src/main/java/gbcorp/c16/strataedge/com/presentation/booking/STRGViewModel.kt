package gbcorp.c16.strataedge.com.presentation.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.domain.model.STRG
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random
import javax.inject.Inject

data class STRGFormUiState(
    val serviceTitle: String = "",
    val isLoading: Boolean = true,
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val companyName: String = "",
    val format: String = "Online conference",
    val date: String = "",
    val time: String = "",
    val addressNote: String = "",
    val comment: String = "",
    val nameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null,
    val dateError: String? = null,
    val timeError: String? = null
)

@HiltViewModel
class STRGViewModel @Inject constructor(
    private val repository: TVRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val serviceId: String = checkNotNull(savedStateHandle["serviceId"])

    private val _uiState = MutableStateFlow(STRGFormUiState())
    val uiState: StateFlow<STRGFormUiState> = _uiState.asStateFlow()

    init {
        loadServiceDetails()
    }

    private fun loadServiceDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val service = repository.getServiceById(serviceId)
            _uiState.update { it.copy(isLoading = false, serviceTitle = service?.title ?: "IT Consultation") }
        }
    }

    fun onEvent(event: STRGFormEvent) {
        when (event) {
            is STRGFormEvent.FullNameChanged -> _uiState.update { it.copy(fullName = event.name, nameError = null) }
            is STRGFormEvent.PhoneChanged -> _uiState.update { it.copy(phone = event.phone, phoneError = null) }
            is STRGFormEvent.EmailChanged -> _uiState.update { it.copy(email = event.email, emailError = null) }
            is STRGFormEvent.CompanyNameChanged -> _uiState.update { it.copy(companyName = event.companyName) }
            is STRGFormEvent.FormatChanged -> _uiState.update { it.copy(format = event.format) }
            is STRGFormEvent.DateChanged -> _uiState.update { it.copy(date = event.date, dateError = null) }
            is STRGFormEvent.TimeChanged -> _uiState.update { it.copy(time = event.time, timeError = null) }
            is STRGFormEvent.AddressNoteChanged -> _uiState.update { it.copy(addressNote = event.note) }
            is STRGFormEvent.CommentChanged -> _uiState.update { it.copy(comment = event.comment) }
        }
    }

    private fun validateForm(): Boolean {
        val state = _uiState.value
        var isValid = true
        var nameErr: String? = null
        var phoneErr: String? = null
        var emailErr: String? = null
        var dateErr: String? = null
        var timeErr: String? = null

        if (state.fullName.isBlank()) { nameErr = "Required field"; isValid = false }
        if (state.phone.isBlank()) { phoneErr = "Required field"; isValid = false }
        if (state.email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(state.email).matches()) {
            emailErr = "Invalid email address"; isValid = false
        }
        if (state.date.isBlank()) { dateErr = "Required field"; isValid = false }
        if (state.time.isBlank()) { timeErr = "Required field"; isValid = false }

        _uiState.update {
            it.copy(
                nameError = nameErr,
                phoneError = phoneErr,
                emailError = emailErr,
                dateError = dateErr,
                timeError = timeErr
            )
        }
        return isValid
    }

    fun submitBooking(onSuccess: (String) -> Unit) {
        if (!validateForm()) return

        viewModelScope.launch {
            val state = _uiState.value
            val dateStr = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
            val randomDigits = Random.nextInt(1000, 9999)
            val bookingNumber = "TV-$dateStr-$randomDigits"
            val bookingId = java.util.UUID.randomUUID().toString()

            val booking = STRG(
                id = bookingId,
                bookingNumber = bookingNumber,
                fullName = state.fullName,
                phone = state.phone,
                email = state.email,
                companyName = state.companyName.takeIf { it.isNotBlank() },
                serviceTitle = state.serviceTitle,
                format = state.format,
                date = state.date,
                time = state.time,
                addressNote = state.addressNote.takeIf { it.isNotBlank() },
                comment = state.comment.takeIf { it.isNotBlank() },
                createdAt = System.currentTimeMillis(),
                status = "Confirmed"
            )

            repository.saveBooking(booking)
            onSuccess(bookingNumber)
        }
    }
}

sealed class STRGFormEvent {
    data class FullNameChanged(val name: String) : STRGFormEvent()
    data class PhoneChanged(val phone: String) : STRGFormEvent()
    data class EmailChanged(val email: String) : STRGFormEvent()
    data class CompanyNameChanged(val companyName: String) : STRGFormEvent()
    data class FormatChanged(val format: String) : STRGFormEvent()
    data class DateChanged(val date: String) : STRGFormEvent()
    data class TimeChanged(val time: String) : STRGFormEvent()
    data class AddressNoteChanged(val note: String) : STRGFormEvent()
    data class CommentChanged(val comment: String) : STRGFormEvent()
}

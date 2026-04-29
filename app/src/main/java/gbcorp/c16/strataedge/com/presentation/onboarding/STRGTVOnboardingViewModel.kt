package gbcorp.c16.strataedge.com.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c16.strataedge.com.data.local.TVAppSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class STRGTVOnboardingViewModel @Inject constructor(
    private val appSettings: TVAppSettings
) : ViewModel() {

    fun completeOnboarding(onSuccess: () -> Unit) {
        viewModelScope.launch {
            appSettings.setOnboardingCompleted(true)
            onSuccess()
        }
    }
}

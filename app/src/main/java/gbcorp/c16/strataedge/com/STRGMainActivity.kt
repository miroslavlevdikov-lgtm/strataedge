package gbcorp.c16.strataedge.com

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import gbcorp.c16.strataedge.com.data.local.TVAppSettings
import gbcorp.c16.strataedge.com.presentation.navigation.TVMainScreen
import gbcorp.c16.strataedge.com.presentation.navigation.TVRoute
import gbcorp.c16.strataedge.com.ui.theme.StrataEdgeTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class STRGMainActivity : ComponentActivity() {

    @Inject
    lateinit var appSettings: TVAppSettings

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StrataEdgeTheme {
                val isOnboardingCompleted by appSettings.isOnboardingCompletedFlow.collectAsState(initial = null)

                if (isOnboardingCompleted != null) {
                    TVMainScreen(
                        startDestination = if (isOnboardingCompleted == true) TVRoute.Home.route else TVRoute.Onboarding.route
                    )
                }
            }
        }
    }
}

package gbcorp.c16.strataedge.com

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import gbcorp.c16.strataedge.com.data.local.TVAppSettings
import gbcorp.c16.strataedge.com.presentation.navigation.TVMainScreen
import gbcorp.c16.strataedge.com.presentation.navigation.TVRoute
import gbcorp.c16.strataedge.com.ui.theme.TitanVenturesTheme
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
            TitanVenturesTheme {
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

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TitanVenturesTheme {
        Greeting("Android")
    }
}
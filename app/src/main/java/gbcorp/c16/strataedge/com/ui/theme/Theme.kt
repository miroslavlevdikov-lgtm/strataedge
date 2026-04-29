package gbcorp.c16.strataedge.com.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = STRGDeepIndigo,
    onPrimary = Color.White,
    primaryContainer = STRGIndigoTint,
    onPrimaryContainer = STRGIndigoDark,
    secondary = STRGSkyBlue,
    onSecondary = Color.White,
    secondaryContainer = STRGSkyTint,
    onSecondaryContainer = STRGSkyDeep,
    tertiary = STRGAmber,
    onTertiary = Color.White,
    tertiaryContainer = STRGAmberTint,
    onTertiaryContainer = STRGAmberDark,
    background = STRGBackground,
    onBackground = STRGSlate900,
    surface = STRGSurface,
    onSurface = STRGSlate900,
    surfaceVariant = STRGIndigoTint,
    onSurfaceVariant = STRGSlate600,
    outline = STRGSlate200,
    error = STRGErrorRed,
    onError = Color.White,
)

@Composable
fun StrataEdgeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

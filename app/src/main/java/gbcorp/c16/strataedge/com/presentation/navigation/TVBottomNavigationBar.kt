package gbcorp.c16.strataedge.com.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem(TVRoute.Home.route, "Home", Icons.Default.Home)
    object Services : BottomNavItem(TVRoute.ServicesList.route, "Services", Icons.AutoMirrored.Filled.List)
    object Portfolio : BottomNavItem(TVRoute.PortfolioList.route, "Portfolio", Icons.Default.Star)
    object Bookings : BottomNavItem(TVRoute.Bookings.route, "Bookings", Icons.Default.DateRange)
    object Settings : BottomNavItem(TVRoute.Settings.route, "Settings", Icons.Default.Settings)
}

val bottomNavItems = listOf(
    BottomNavItem.Home,
    BottomNavItem.Services,
    BottomNavItem.Portfolio,
    BottomNavItem.Bookings,
    BottomNavItem.Settings
)

@Composable
fun TVBottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = bottomNavItems.any { it.route == currentRoute }

    if (showBottomBar) {
        NavigationBar {
            bottomNavItems.forEach { item ->
                NavigationBarItem(
                    selected = currentRoute == item.route,
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(TVRoute.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                    label = { Text(text = item.title) }
                )
            }
        }
    }
}

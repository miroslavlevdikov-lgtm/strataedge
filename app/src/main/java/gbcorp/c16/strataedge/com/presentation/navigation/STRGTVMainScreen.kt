package gbcorp.c16.strataedge.com.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import gbcorp.c16.strataedge.com.presentation.booking.STRGConfirmationScreen
import gbcorp.c16.strataedge.com.presentation.booking.STRGFormScreen
import gbcorp.c16.strataedge.com.presentation.booking.STRGsScreen
import gbcorp.c16.strataedge.com.presentation.home.TVHomeScreen
import gbcorp.c16.strataedge.com.presentation.knowledge.TVArticleDetailsScreen
import gbcorp.c16.strataedge.com.presentation.knowledge.TVKnowledgeBaseScreen
import gbcorp.c16.strataedge.com.presentation.onboarding.TVOnboardingScreen
import gbcorp.c16.strataedge.com.presentation.portfolio.TVCaseDetailsScreen
import gbcorp.c16.strataedge.com.presentation.portfolio.TVPortfolioScreen
import gbcorp.c16.strataedge.com.presentation.services.TVServiceDetailsScreen
import gbcorp.c16.strataedge.com.presentation.services.TVServicesScreen
import gbcorp.c16.strataedge.com.presentation.settings.TVSettingsScreen

@Composable
fun TVMainScreen(startDestination: String = TVRoute.Home.route) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute != TVRoute.Onboarding.route) {
                TVBottomNavigationBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(TVRoute.Onboarding.route) {
                TVOnboardingScreen(
                    onNavigateToHome = {
                        navController.navigate(TVRoute.Home.route) {
                            popUpTo(TVRoute.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(TVRoute.Home.route) {
                TVHomeScreen(
                    onNavigateToService = { serviceId -> navController.navigate(TVRoute.ServiceDetails.createRoute(serviceId)) },
                    onNavigateToArticle = { articleId -> navController.navigate(TVRoute.ArticleDetails.createRoute(articleId)) },
                    onNavigateToServicesList = { navController.navigate(TVRoute.ServicesList.route) }
                )
            }
            composable(TVRoute.ServicesList.route) { 
                TVServicesScreen(
                    onNavigateToServiceDetails = { serviceId -> navController.navigate(TVRoute.ServiceDetails.createRoute(serviceId)) }
                ) 
            }
            composable(TVRoute.ServiceDetails.route) { 
                TVServiceDetailsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onBookConsultation = { serviceId -> navController.navigate(TVRoute.BookingForm.createRoute(serviceId)) }
                ) 
            }
            composable(TVRoute.PortfolioList.route) { 
                TVPortfolioScreen(
                    onNavigateToCaseDetails = { caseId -> navController.navigate(TVRoute.CaseDetails.createRoute(caseId)) }
                ) 
            }
            composable(TVRoute.CaseDetails.route) { 
                TVCaseDetailsScreen(
                    onNavigateBack = { navController.popBackStack() }
                ) 
            }
            composable(TVRoute.KnowledgeBase.route) { 
                TVKnowledgeBaseScreen(
                    onNavigateToArticleDetails = { articleId -> navController.navigate(TVRoute.ArticleDetails.createRoute(articleId)) }
                ) 
            }
            composable(TVRoute.ArticleDetails.route) { 
                TVArticleDetailsScreen(
                    onNavigateBack = { navController.popBackStack() }
                ) 
            }
            composable(TVRoute.Bookings.route) { 
                STRGsScreen() 
            }
            composable(TVRoute.BookingForm.route) { 
                STRGFormScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToConfirmation = { bookingId -> navController.navigate(TVRoute.BookingConfirmation.createRoute(bookingId)) }
                ) 
            }
            composable(TVRoute.BookingConfirmation.route) { backStackEntry ->
                val bookingId = backStackEntry.arguments?.getString("bookingId") ?: ""
                STRGConfirmationScreen(
                    bookingId = bookingId,
                    onNavigateToHome = { 
                        navController.navigate(TVRoute.Home.route) {
                            popUpTo(TVRoute.Home.route) { inclusive = true }
                        }
                    },
                    onNavigateToBookings = {
                        navController.navigate(TVRoute.Bookings.route) {
                            popUpTo(TVRoute.Home.route) { inclusive = false }
                        }
                    }
                ) 
            }
            composable(TVRoute.Settings.route) { 
                TVSettingsScreen() 
            }
        }
    }
}

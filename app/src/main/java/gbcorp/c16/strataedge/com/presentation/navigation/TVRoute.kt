package gbcorp.c16.strataedge.com.presentation.navigation

sealed class TVRoute(val route: String) {
    object Onboarding : TVRoute("onboarding")
    object Home : TVRoute("home")
    
    object ServicesList : TVRoute("services_list")
    object ServiceDetails : TVRoute("service_details/{serviceId}") {
        fun createRoute(serviceId: String) = "service_details/$serviceId"
    }

    object PortfolioList : TVRoute("portfolio_list")
    object CaseDetails : TVRoute("case_details/{caseId}") {
        fun createRoute(caseId: String) = "case_details/$caseId"
    }

    object KnowledgeBase : TVRoute("knowledge_base")
    object ArticleDetails : TVRoute("article_details/{articleId}") {
        fun createRoute(articleId: String) = "article_details/$articleId"
    }

    object Bookings : TVRoute("bookings")
    object BookingForm : TVRoute("booking_form/{serviceId}") {
        fun createRoute(serviceId: String) = "booking_form/$serviceId"
    }
    object BookingConfirmation : TVRoute("booking_confirmation/{bookingId}") {
        fun createRoute(bookingId: String) = "booking_confirmation/$bookingId"
    }

    object Settings : TVRoute("settings")
}

package gbcorp.c16.strataedge.com.domain.model

data class STRGTVService(
    val id: String,
    val title: String,
    val category: String,
    val shortDescription: String,
    val fullDescription: String,
    val image: String,
    val isPopular: Boolean,
    val benefits: List<String>,
    val stages: List<String>,
    val outcomes: List<String>
)

data class TVCase(
    val id: String,
    val title: String,
    val category: String,
    val clientType: String,
    val summary: String,
    val challenge: String,
    val solution: String,
    val result: String,
    val image: String
)

data class TVArticle(
    val id: String,
    val title: String,
    val topic: String,
    val summary: String,
    val content: String,
    val image: String,
    val publishedAt: String
)

data class STRG(
    val id: String,
    val bookingNumber: String,
    val fullName: String,
    val phone: String,
    val email: String,
    val companyName: String?,
    val serviceTitle: String,
    val format: String,
    val date: String,
    val time: String,
    val addressNote: String?,
    val comment: String?,
    val createdAt: Long,
    val status: String
)

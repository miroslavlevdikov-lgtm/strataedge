package gbcorp.c16.strataedge.com.domain.repository

import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.model.STRG
import gbcorp.c16.strataedge.com.domain.model.TVCase
import gbcorp.c16.strataedge.com.domain.model.STRGTVService
import kotlinx.coroutines.flow.Flow

interface TVRepository {
    suspend fun getServices(): List<STRGTVService>
    suspend fun getServiceById(id: String): STRGTVService?
    
    suspend fun getCases(): List<TVCase>
    suspend fun getCaseById(id: String): TVCase?
    
    suspend fun getArticles(): List<TVArticle>
    suspend fun getArticleById(id: String): TVArticle?
    
    suspend fun saveBooking(booking: STRG)
    fun getBookings(): Flow<List<STRG>>
}

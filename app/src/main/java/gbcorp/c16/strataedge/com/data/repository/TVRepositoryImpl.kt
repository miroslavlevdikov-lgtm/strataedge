package gbcorp.c16.strataedge.com.data.repository

import gbcorp.c16.strataedge.com.data.local.STRGDao
import gbcorp.c16.strataedge.com.data.local.toDomainModel
import gbcorp.c16.strataedge.com.data.local.toEntity
import gbcorp.c16.strataedge.com.data.mock.TVMockDataProvider
import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.model.STRG
import gbcorp.c16.strataedge.com.domain.model.TVCase
import gbcorp.c16.strataedge.com.domain.model.STRGTVService
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TVRepositoryImpl @Inject constructor(
    private val bookingDao: STRGDao
) : TVRepository {
    
    override suspend fun getServices(): List<STRGTVService> {
        return TVMockDataProvider.services
    }

    override suspend fun getServiceById(id: String): STRGTVService? {
        return TVMockDataProvider.services.find { it.id == id }
    }

    override suspend fun getCases(): List<TVCase> {
        return TVMockDataProvider.cases
    }

    override suspend fun getCaseById(id: String): TVCase? {
        return TVMockDataProvider.cases.find { it.id == id }
    }

    override suspend fun getArticles(): List<TVArticle> {
        return TVMockDataProvider.articles
    }

    override suspend fun getArticleById(id: String): TVArticle? {
        return TVMockDataProvider.articles.find { it.id == id }
    }

    override suspend fun saveBooking(booking: STRG) {
        bookingDao.insertBooking(booking.toEntity())
    }

    override fun getBookings(): Flow<List<STRG>> {
        return bookingDao.getAllBookings().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }
}

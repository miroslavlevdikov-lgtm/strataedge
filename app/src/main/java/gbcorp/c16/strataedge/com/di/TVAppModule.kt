package gbcorp.c16.strataedge.com.di

import android.app.Application
import androidx.room.Room
import gbcorp.c16.strataedge.com.data.local.TVAppSettings
import gbcorp.c16.strataedge.com.data.local.STRGDao
import gbcorp.c16.strataedge.com.data.local.STRGTVDatabase
import gbcorp.c16.strataedge.com.data.repository.TVRepositoryImpl
import gbcorp.c16.strataedge.com.domain.repository.TVRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TVAppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): STRGTVDatabase {
        return Room.databaseBuilder(
            app,
            STRGTVDatabase::class.java,
            "tv_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideBookingDao(db: STRGTVDatabase): STRGDao {
        return db.bookingDao()
    }

    @Provides
    @Singleton
    fun provideAppSettings(app: Application): TVAppSettings {
        return TVAppSettings(app)
    }

    @Provides
    @Singleton
    fun provideRepository(bookingDao: STRGDao): TVRepository {
        return TVRepositoryImpl(bookingDao)
    }
}

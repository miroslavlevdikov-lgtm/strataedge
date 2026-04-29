package gbcorp.c16.strataedge.com.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface STRGDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: STRGEntity)

    @Query("SELECT * FROM tv_bookings ORDER BY createdAt DESC")
    fun getAllBookings(): Flow<List<STRGEntity>>
}

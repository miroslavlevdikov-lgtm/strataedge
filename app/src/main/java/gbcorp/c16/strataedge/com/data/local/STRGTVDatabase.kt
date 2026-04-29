package gbcorp.c16.strataedge.com.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [STRGEntity::class], version = 1, exportSchema = false)
abstract class STRGTVDatabase : RoomDatabase() {
    abstract fun bookingDao(): STRGDao
}

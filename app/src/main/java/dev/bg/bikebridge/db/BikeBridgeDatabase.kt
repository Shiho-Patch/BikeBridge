package dev.bg.bikebridge.db

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.bg.bikebridge.data.db.Passkey
import dev.bg.bikebridge.db.dao.PasskeyDao

@Database(
    entities = [Passkey::class],
    version = 1,
    exportSchema = true
)
abstract class BikeBridgeDatabase : RoomDatabase() {
    abstract fun getPasskeyDao(): PasskeyDao
}

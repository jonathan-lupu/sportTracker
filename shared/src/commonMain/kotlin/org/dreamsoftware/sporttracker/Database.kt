package org.dreamsoftware.sporttracker

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import org.dreamsoftware.sporttracker.team.DatabaseSeeder
import org.dreamsoftware.sporttracker.team.TeamDAO
import org.dreamsoftware.sporttracker.team.TeamEntity

@Database(entities = [TeamEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun teamDAO(): TeamDAO

    fun getRoomDatabase(
        builder: RoomDatabase.Builder<AppDatabase>
    ): AppDatabase {
        val db = builder
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()

        // Launch a background coroutine to seed data if empty
        CoroutineScope(Dispatchers.IO).launch {
            val dao = db.teamDAO()
            DatabaseSeeder.seedIfEmpty(dao)
        }

        return db
    }

}

// The Room compiler generates the `actual` implementations.
@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}


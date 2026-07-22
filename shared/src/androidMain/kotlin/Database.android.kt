package org.dreamsoftware.sporttracker

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import org.dreamsoftware.sporttracker.AppDatabase

// Global context holder initialized from MainActivity
lateinit var applicationContext: Context

actual fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val appContext = applicationContext.applicationContext
    val dbFile = appContext.getDatabasePath("my_room.db")
    return Room.databaseBuilder<AppDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
}
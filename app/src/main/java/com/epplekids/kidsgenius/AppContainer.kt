package com.epplekids.kidsgenius

import android.content.Context
import androidx.room.Room
import com.epplekids.kidsgenius.data.AppDatabase
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.ParentalControlManager
import com.epplekids.kidsgenius.data.SyncManager

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java,
        "kids_genius_db"
    ).build()

    val repository = AppRepository(database)
    val syncManager = SyncManager()
    val parentalControlManager = ParentalControlManager(context)
}
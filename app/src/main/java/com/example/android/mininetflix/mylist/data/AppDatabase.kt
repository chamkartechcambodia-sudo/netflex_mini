package com.example.android.mininetflix.mylist.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Sprint 9 — single-table Room database for the app.
// Classic Kotlin singleton with double-checked locking + @Volatile so
// multiple Fragments calling getInstance() concurrently share ONE database.
@Database(entities = [FavoriteMovie::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    // applicationContext — never an Activity / Fragment context,
                    // otherwise the DB holds a reference to a dying view tree.
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mini_netflix.db"
                ).build().also { instance = it }
            }
    }
}

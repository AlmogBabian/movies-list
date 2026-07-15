package com.example.movies_list.data.local_db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.movies_list.data.models.Movie
import com.example.movies_list.data.models.Profile

@Database(entities = [Movie::class,Profile::class], version = 3, exportSchema = false)
abstract class MovieItemDB: RoomDatabase() {
    abstract fun movieItemDAO(): MovieItemDAO

    companion object {

        @Volatile
        private var instance: MovieItemDB? = null

        fun getDatabase(context: Context) = instance ?: synchronized(this) {
            Room.databaseBuilder(
                context.applicationContext,
                MovieItemDB::class.java,
                "movie_itemsDB"
            ).fallbackToDestructiveMigration().build().also {
                instance = it
            }

        }
    }
}
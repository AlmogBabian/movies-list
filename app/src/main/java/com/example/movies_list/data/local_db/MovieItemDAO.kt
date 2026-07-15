package com.example.movies_list.data.local_db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.movies_list.data.models.Movie
import com.example.movies_list.data.models.Profile


@Dao
interface MovieItemDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addMovieItem(movieItem: Movie)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addMovieItems(movieItems: List<Movie>)

    @Update
    suspend fun updateMovieItem(movieItem: Movie)

    @Delete
    suspend fun deleteMovieItem(vararg movieItem: Movie)

    @Query("SELECT * FROM Movies WHERE category = :type")
    fun getMoviesByType(type: String): LiveData<List<Movie>>

    @Query("SELECT * FROM Movies WHERE id = :id")
    fun getMovieItem(id:Int): LiveData<Movie?>

    @Query("SELECT * FROM Movies")
    fun getAllMovies(): LiveData<List<Movie>>

    @Query("SELECT * FROM Movies WHERE category IN ('Saved','Custom')")
    fun getUserMovies(): LiveData<List<Movie>>

    @Query("SELECT * FROM Movies WHERE LOWER(title) LIKE LOWER(:query)")
    fun searchMovies(query: String): LiveData<List<Movie>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: Profile)

    @Update
    suspend fun updateProfile(profile: Profile)

    @Query("SELECT * FROM Profile LIMIT 1")
    fun getProfile(): LiveData<Profile?>


}


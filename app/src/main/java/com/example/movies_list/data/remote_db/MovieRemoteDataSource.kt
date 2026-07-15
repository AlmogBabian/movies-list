package com.example.movies_list.data.remote_db

import android.util.Log
import com.example.movies_list.utils.Constants
import javax.inject.Inject

class MovieRemoteDataSource @Inject constructor(private val movieService: MovieService): BaseDataSource() {

    suspend fun getAvailableMovies() =
        getResult { movieService.getAvailableMovies(Constants.API_KEY) }
    suspend fun getPopularMovies() =
        getResult { movieService.getPopularMovies(Constants.API_KEY) }
    suspend fun getMovie(id: Int) =
        getResult { movieService.getMovie(id, Constants.API_KEY) }


    suspend fun searchMovie(query: String) =
        getResult {
            val response = movieService.searchMovie(query, Constants.API_KEY)

            Log.d("API_TEST", "CODE: ${response.code()}")
            Log.d("API_TEST", "BODY: ${response.body()?.results}")

            response
        }


}
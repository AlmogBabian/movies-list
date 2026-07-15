package com.example.movies_list.data.remote_db

import com.example.movies_list.data.models.AllMedia
import com.example.movies_list.data.models.Movie
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Path


interface MovieService {

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String
    ): Response<AllMedia>

    @GET("movie/now_playing")
    suspend fun getAvailableMovies(
        @Query("api_key") apiKey: String
    ): Response<AllMedia>

    @GET("movie/{id}")
    suspend fun getMovie(
        @Path("id") id: Int,
        @Query("api_key") apiKey: String
    ): Response<Movie>

    @GET("search/movie")
    suspend fun searchMovie(
        @Query("query") query: String,
        @Query("api_key") apiKey: String
    ): Response<AllMedia>

}
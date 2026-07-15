package com.example.movies_list.data.repositories
import androidx.lifecycle.LiveData
import com.example.movies_list.data.local_db.MovieItemDAO
import com.example.movies_list.data.models.Movie
import com.example.movies_list.data.models.Profile
import com.example.movies_list.data.remote_db.MovieRemoteDataSource
import com.example.movies_list.utils.performFetchingAndSaving
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoviesRepository @Inject constructor(private  val remoteDataSource: MovieRemoteDataSource,
                                           private val localDataSource: MovieItemDAO){

    fun getPopular() = performFetchingAndSaving(
        {localDataSource.getMoviesByType("popular")},
        {remoteDataSource.getPopularMovies()},
        {result ->
            localDataSource.addMovieItems(
                result.results?.map {it.copy(category = "popular")} ?: emptyList()

            )
        }

    )

    fun getAvailable() = performFetchingAndSaving(
        {localDataSource.getMoviesByType("Available")},
        {remoteDataSource.getAvailableMovies()},
        {result ->
            localDataSource.addMovieItems(
                result.results?.map { it.copy(category = "Available")} ?: emptyList()
    )
            }

            )

    fun getMovie(id: Int) = performFetchingAndSaving(
        {localDataSource.getMovieItem(id)},
        {remoteDataSource.getMovie(id)},
        {localDataSource.addMovieItem(it)}
    )

    suspend fun insert(movie: Movie) {
        localDataSource.addMovieItem(movie)
    }

    suspend fun update(movie: Movie) {
        localDataSource.updateMovieItem(movie)
    }

    fun getAllLocalMovies() = localDataSource.getUserMovies()

    suspend fun delete(movie: Movie) {
        localDataSource.deleteMovieItem(movie)
    }

    fun search(query: String) = performFetchingAndSaving(
        { localDataSource.searchMovies("%$query%") },
        { remoteDataSource.searchMovie(query) },
        { result ->
            localDataSource.addMovieItems(
                result.results.map { it.copy(category = "search") }

            )
        }
    )
    val profile: LiveData<Profile?> = localDataSource.getProfile()
    suspend fun saveProfile(profile: Profile) = localDataSource.insertProfile(profile)
    suspend fun updateProfile(profile: Profile) = localDataSource.updateProfile(profile)

}


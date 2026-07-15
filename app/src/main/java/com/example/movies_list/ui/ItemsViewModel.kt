package com.example.movies_list.ui


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies_list.data.models.Movie
import com.example.movies_list.data.repositories.MoviesRepository
import com.example.movies_list.utils.Resource
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.switchMap
import androidx.lifecycle.liveData




@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val repository: MoviesRepository
) : ViewModel() {

    val popularMovies = repository.getPopular()
    val availableMovies = repository.getAvailable()

    private val _selectedCatalogMovie = MutableLiveData<Movie>()
    val selectedCatalogMovie: LiveData<Movie> = _selectedCatalogMovie

    fun setSelectedCatalogMovie(movie: Movie) {
        _selectedCatalogMovie.value = movie
    }

    fun addItem(movie: Movie) {
        viewModelScope.launch {
            repository.insert(movie)
        }
    }

    fun updateItem(movie: Movie) {
        viewModelScope.launch {
            repository.update(movie)
        }
    }

    val localMovies = repository.getAllLocalMovies()

    private val _currentItem = MutableLiveData<Movie>()
    val currentItem: LiveData<Movie> = _currentItem

    fun setMovieItem(movie: Movie) {
        _currentItem.value = movie
    }

    fun deleteItem(movie: Movie) {
        viewModelScope.launch {
            repository.delete(movie)
        }
    }

    private val _searchQuery = MutableLiveData<String>()

    val searchResults: LiveData<Resource<List<Movie>>> =
        _searchQuery.switchMap { query ->
            liveData {
                emitSource(repository.search(query))
            }
        }

    fun searchMovies(query: String) {
        _searchQuery.value = query
    }



}

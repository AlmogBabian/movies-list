package com.example.movies_list.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies_list.data.models.Profile
import com.example.movies_list.data.repositories.MoviesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: MoviesRepository
) : ViewModel() {

    val existProfile: LiveData<Profile?> = repository.profile

    fun saveProfile(profile: Profile) = viewModelScope.launch {
        repository.saveProfile(profile)
    }

    fun updateProfile(profile: Profile) = viewModelScope.launch {
        repository.updateProfile(profile)
    }

    fun saveProfile(userName: String, bio: String?, genre: String?,image: String?) {
        viewModelScope.launch {
            val profile = Profile(
                id = 1,
                bio = bio,
                userName = userName,
                photo = image,
                genre = genre
            )
            repository.saveProfile(profile)
        }


    }

}
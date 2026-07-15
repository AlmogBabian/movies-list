package com.example.movies_list.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.movies_list.data.models.LocationLiveData

class MainActivityVM(application: Application): AndroidViewModel(application) {
    val location : LiveData<String> = LocationLiveData(application.applicationContext)
}
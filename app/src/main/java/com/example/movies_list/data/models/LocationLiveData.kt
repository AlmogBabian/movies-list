package com.example.movies_list.data.models
import android.content.Context
import android.os.Looper
import androidx.lifecycle.LiveData
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import java.util.concurrent.TimeUnit
import kotlin.let


class LocationLiveData(context: Context): LiveData<String>() {
    private val locationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)


    private val locationRequest = LocationRequest.Builder(
        Priority.PRIORITY_HIGH_ACCURACY,
        10000L
    ).setMinUpdateDistanceMeters(5f)
        .build()

    private val locationCallback = object : LocationCallback(){
        override fun onLocationResult(p0: LocationResult) {
            p0.lastLocation?.let {
                postValue("${it.latitude},${it.longitude}")
            }
        }
    }

    override fun onActive() {
        super.onActive()
        locationClient.requestLocationUpdates(locationRequest,locationCallback,
            Looper.getMainLooper())
    }

    override fun onInactive() {
        super.onInactive()
        locationClient.removeLocationUpdates(locationCallback)
    }
}
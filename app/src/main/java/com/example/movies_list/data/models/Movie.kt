package com.example.movies_list.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "Movies")
data class Movie(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String = "",

    val overview: String = "",

    @SerializedName("poster_path")
    val image: String? = null,

    @SerializedName("release_date")
    val releaseYear: String? = null,

    @SerializedName("vote_average")
    val rating: Double? = null,

    val category: String = ""
)

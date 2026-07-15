package com.example.movies_list.data.models
import com.google.gson.annotations.SerializedName

data class AllMedia (
    val dates: Dates? = null,

    val page: Int?,

    val results: List<Movie> = emptyList(),

    @SerializedName("total_pages")
    val totalPages: Int?,

    @SerializedName("total_results")
    val totalResults: Int?

)
{}
package com.example.movies_list.utils

object Constants {
    const val BASE_URL = "https://api.themoviedb.org/3/"
    const val API_KEY = "e94436f3d2b9712c38041f1819c13964"

    const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"


    fun buildImageUrl(raw: String?): String? {
        if (raw.isNullOrBlank()) return null
        val r = raw.trim()
        return if (r.startsWith("http", ignoreCase = true) ||
            r.startsWith("content://", ignoreCase = true) ||
            r.startsWith("file://", ignoreCase = true)
        ) r else IMAGE_BASE_URL + r
    }

    fun yearFromReleaseDate(releaseDate: String?): String {
        if (releaseDate.isNullOrBlank()) return ""
        return releaseDate.take(4)
    }
}

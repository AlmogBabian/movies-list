package com.example.movies_list.data.remote_db

import com.example.movies_list.utils.Resource
import retrofit2.Response


abstract class  BaseDataSource {

    protected suspend fun <T> getResult(call: suspend () -> Response<T>): Resource<T> {
        try {
            val result = call()
            if (result.isSuccessful) {
                val body = result.body()
                if (body != null) return Resource.success(body)
            }
         return Resource.error(
            "Network call has failed for the following reason: " +
                    "${result.message()} ${result.code()}"
        )
    }catch (e : Exception){
        return Resource.error(
            ("Network call has failed for the following reason: " +
                    (e.localizedMessage ?: e.toString())
                        )

      )

    }

    }
}


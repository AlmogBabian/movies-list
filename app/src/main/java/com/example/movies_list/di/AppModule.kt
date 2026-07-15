package com.example.movies_list.di
import android.content.Context
import com.example.movies_list.data.local_db.MovieItemDB
import com.example.movies_list.data.remote_db.MovieService
import com.example.movies_list.utils.Constants
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.internal.Contexts
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson): Retrofit {
        return Retrofit.Builder().baseUrl(Constants.BASE_URL).addConverterFactory(
            GsonConverterFactory.create(gson)
        ).build()
    }

    @Provides
    fun createGson(): Gson = GsonBuilder().create()

    @Provides
    fun provideMovieService(retrofit: Retrofit): MovieService = retrofit.create(MovieService::class.java)

    @Provides
    @Singleton

    fun provideLocalDB(@ApplicationContext appContext: Context) : MovieItemDB =
        MovieItemDB.getDatabase(appContext)

    @Provides
    @Singleton
    fun provideDAO(db: MovieItemDB) = db.movieItemDAO()

}

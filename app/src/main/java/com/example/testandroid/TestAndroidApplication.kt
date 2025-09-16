package com.example.testandroid

import android.app.Application
import com.example.testandroid.data.remote.RemoteDataSource
import com.example.testandroid.data.remote.RemoteDataSourceImpl
import com.example.testandroid.data.repository.UserRepositoryImpl
import com.example.testandroid.domain.repository.UserRepository
import com.example.testandroid.domain.usecase.GetUsersUseCase
import com.example.testandroid.network.ApiService
import com.example.testandroid.viewmodel.UserViewModelFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TestAndroidApplication : Application() {

    // Network
    private val loggingInterceptor by lazy {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    private val okHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    private val apiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    // Data sources
    private val remoteDataSource: RemoteDataSource by lazy {
        RemoteDataSourceImpl(apiService)
    }

    // Repository
    private val userRepository: UserRepository by lazy {
        UserRepositoryImpl(remoteDataSource)
    }

    // Use cases
    private val getUsersUseCase by lazy {
        GetUsersUseCase(userRepository)
    }

    // ViewModelFactory
    val userViewModelFactory: UserViewModelFactory by lazy {
        UserViewModelFactory(getUsersUseCase)
    }
}

package com.example.testandroid.network

import com.example.testandroid.data.remote.dto.UserDto
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<UserDto>>
}

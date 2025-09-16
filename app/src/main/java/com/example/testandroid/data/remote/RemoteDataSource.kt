package com.example.testandroid.data.remote

import com.example.testandroid.network.ApiService
import com.example.testandroid.data.remote.dto.UserDto
import retrofit2.Response

interface RemoteDataSource {
    suspend fun getUsers(): Response<List<UserDto>>
}

class RemoteDataSourceImpl(private val apiService: ApiService) : RemoteDataSource {
    override suspend fun getUsers(): Response<List<UserDto>> {
        return apiService.getUsers()
    }
}

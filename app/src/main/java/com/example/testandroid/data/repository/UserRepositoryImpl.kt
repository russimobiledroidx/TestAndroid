package com.example.testandroid.data.repository

import com.example.testandroid.data.remote.RemoteDataSource
import com.example.testandroid.data.remote.dto.toDomain
import com.example.testandroid.domain.entity.User
import com.example.testandroid.domain.repository.UserRepository
import com.example.testandroid.utils.Result

class UserRepositoryImpl(
    private val remoteDataSource: RemoteDataSource
) : UserRepository {

    override suspend fun getUsers(): Result<List<User>> {
        return try {
            val response = remoteDataSource.getUsers()
            if (response.isSuccessful && response.body() != null) {
                val users = response.body()!!.map { it.toDomain() }
                Result.Success(users)
            } else {
                Result.Error("Failed to fetch users: ${response.message()}")
            }
        } catch (e: Exception) {
            Result.Error("Network error: ${e.message ?: "Unknown error"}")
        }
    }
}
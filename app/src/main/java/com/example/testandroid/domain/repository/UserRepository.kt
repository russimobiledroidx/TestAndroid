package com.example.testandroid.domain.repository

import com.example.testandroid.domain.entity.User
import com.example.testandroid.utils.Result

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}
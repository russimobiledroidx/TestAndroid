package com.example.testandroid.domain.usecase

import com.example.testandroid.domain.entity.User
import com.example.testandroid.domain.repository.UserRepository
import com.example.testandroid.utils.Result

class GetUsersUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(): Result<List<User>> {
        return repository.getUsers()
    }
}

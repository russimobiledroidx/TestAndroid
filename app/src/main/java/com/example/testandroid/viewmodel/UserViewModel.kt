package com.example.testandroid.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testandroid.domain.entity.User
import com.example.testandroid.domain.usecase.GetUsersUseCase
import com.example.testandroid.utils.Result
import kotlinx.coroutines.launch

class UserViewModel(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _users = MutableLiveData<Result<List<User>>>()
    val users: LiveData<Result<List<User>>> = _users

    init {
        fetchUsers()
    }

    private fun fetchUsers() {
        _users.value = Result.Loading

        viewModelScope.launch {
            val result = getUsersUseCase()
            _users.value = result
        }
    }

    fun retryFetch() {
        fetchUsers()
    }
}

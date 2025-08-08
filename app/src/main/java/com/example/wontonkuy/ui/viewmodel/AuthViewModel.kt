package com.example.wontonkuy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wontonkuy.domain.model.User
import com.example.wontonkuy.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginResult = MutableStateFlow<User?>(null)
    val loginResult: StateFlow<User?> = _loginResult

    private val _registerSuccess = MutableStateFlow(false)
    val registerSuccess: StateFlow<Boolean> = _registerSuccess

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val user = repository.loginUser(username, password)
            _loginResult.value = user
        }
    }

    fun register(username: String, password: String, role: String) {
        viewModelScope.launch {
            val exists = repository.isUsernameExists(username)
            if (!exists) {
                val user = User(username = username, password = password)
                repository.registerUser(user)
                _registerSuccess.value = true
            } else {
                _registerSuccess.value = false
            }
        }
    }

    fun resetRegisterStatus() {
        _registerSuccess.value = false
    }

    fun resetLoginStatus() {
        _loginResult.value = null
    }
}

package com.example.moneymate.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moneymate.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableSharedFlow<String>()
    val error = _error.asSharedFlow()

    private val _loginSuccess = MutableSharedFlow<Unit>()
    val loginSuccess = _loginSuccess.asSharedFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.login(email, password)
                .onSuccess {
                    _loginSuccess.emit(Unit)
                }
                .onFailure {
                    _error.emit(it.message ?: "Login failed")
                }
            _isLoading.value = false
        }
    }

    fun register(email: String, password: String, fullName: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.register(email, password, fullName)
                .onSuccess {
                    // Navigate to login or auto-login
                }
                .onFailure {
                    _error.emit(it.message ?: "Registration failed")
                }
            _isLoading.value = false
        }
    }
}

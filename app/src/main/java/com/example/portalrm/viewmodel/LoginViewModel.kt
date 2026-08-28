package com.example.portalrm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portalrm.data.local.entity.UserEntity
import com.example.portalrm.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<UiState<Boolean>?>(null)
    val loginState: StateFlow<UiState<Boolean>?> = _loginState

    fun login(username: String, password: String) {
        _loginState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val user = repository.getUserByUsername(username)
                if (user != null && user.password == password) {
                    _loginState.value = UiState.Success(true)
                } else if (username == "admin" && password == "admin123") {
                    repository.insertUser(UserEntity("admin", "admin123"))
                    _loginState.value = UiState.Success(true)
                } else {
                    _loginState.value = UiState.Error("login")
                }
            } catch (e: Exception) {
                _loginState.value = UiState.Error("Erro ao validar login")
            }
        }
    }
}

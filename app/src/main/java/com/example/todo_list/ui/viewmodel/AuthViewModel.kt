package com.example.todo_list.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo_list.data.AuthRepository
import com.example.todo_list.data.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface AuthUiState {
    object Loading : AuthUiState
    object Unauthenticated : AuthUiState
    data class Authenticated(val session: UserSession) : AuthUiState
    data class Error(val message: String) : AuthUiState
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Loading)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        authRepository.observeAuthState()
            .onEach { session ->
                _uiState.value = if (session == null) AuthUiState.Unauthenticated else AuthUiState.Authenticated(session)
            }
            .launchIn(viewModelScope)
    }

    fun signUp(email: String, password: String) {
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            val res = authRepository.signUp(email, password)
            res.onSuccess { session ->
                _uiState.value = AuthUiState.Authenticated(session)
            }.onFailure {
                _uiState.value = AuthUiState.Error(it.message ?: "Erro")
            }
        }
    }

    fun signIn(email: String, password: String) {
        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            val res = authRepository.signIn(email, password)
            res.onSuccess { session ->
                _uiState.value = AuthUiState.Authenticated(session)
            }.onFailure {
                _uiState.value = AuthUiState.Error(it.message ?: "Erro")
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
        }
    }
}

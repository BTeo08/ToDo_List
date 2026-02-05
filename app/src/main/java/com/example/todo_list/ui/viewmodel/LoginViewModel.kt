package com.example.todo_list.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String){
        _uiState.update{
            it.copy(email = email, error = validateFields(email, it.password))
        }
    }
    fun onPasswordChange(password: String){
        _uiState.update{
            it.copy(password = password, error = validateFields(it.email, password))
        }
    }
    fun onLogin(){
        val state = uiState.value
        if (state.error.isEmpty()){

        }
    }
    private fun validateFields(email: String, password: String): String{
        return if (email.isBlank() || password.isBlank()) "Preencha todos os campos"
        else ""
    }
}


data class LoginUiState(
    val email: String ="",
    val password: String = "",
    val error: String = "",
    val isLoading : Boolean = false
)
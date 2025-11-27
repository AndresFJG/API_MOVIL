package com.example.authandroid.presentation.auth.register

data class RegisterUiState(
    val userName: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val success: Boolean = false
)

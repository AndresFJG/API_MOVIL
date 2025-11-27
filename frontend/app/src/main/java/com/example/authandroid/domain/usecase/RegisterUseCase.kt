package com.example.authandroid.domain.usecase

import com.example.authandroid.core.util.Result
import com.example.authandroid.domain.model.User
import com.example.authandroid.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        userName: String,
        email: String,
        password: String
    ): Result<User> {
        return try {
            val user = repository.register(userName, email, password)
            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error inesperado")
        }
    }
}

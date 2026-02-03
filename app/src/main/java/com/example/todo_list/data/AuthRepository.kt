package com.example.todo_list.data

import kotlinx.coroutines.flow.Flow

data class UserSession(val uid: String, val email: String?)

interface AuthRepository {
    fun observeAuthState(): Flow<UserSession?>
    suspend fun signUp(email: String, password: String): Result<UserSession>
    suspend fun signIn(email: String, password: String): Result<UserSession>
    suspend fun signOut(): Result<Unit>
}

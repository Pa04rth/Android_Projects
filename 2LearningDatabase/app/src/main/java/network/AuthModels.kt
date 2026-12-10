package network

import android.R

data class SignupRequest(
    val name: String,
    val email: String,
    val password: String
)
data class SigninRequest(
    val email: String,
    val password: String
)
data class UserResponse(
    val id: Int,
    val name: String,
    val email: String
)
data class AuthResponse(
    val message: String,
    val token: String,
    val user: UserResponse
)
package network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi{
    @POST("signup")
    suspend fun signUp(
        @Body request: SignupRequest
    ): Response<AuthResponse>

    @POST("signin")
    suspend fun signIn(
        @Body request: SigninRequest
    ): Response<AuthResponse>
}
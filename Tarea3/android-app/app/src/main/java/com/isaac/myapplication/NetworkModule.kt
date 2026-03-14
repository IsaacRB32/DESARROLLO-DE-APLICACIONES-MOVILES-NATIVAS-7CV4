package com.isaac.myapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

// Modelos de datos para el JSON
data class UserRequest(val username: String, val password: String)
data class AuthResponse(val message: String)
data class StatusResponse(val status: String, val message: String)

// Interfaz de los Endpoints
interface ApiService {
    @GET("/")
    suspend fun checkStatus(): StatusResponse

    @POST("/registro")
    suspend fun register(@Body request: UserRequest): AuthResponse

    @POST("/login")
    suspend fun login(@Body request: UserRequest): AuthResponse
}

// Singleton de Retrofit
object RetrofitClient {
    private const val BASE_URL = "http://192.168.0.97:5000/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
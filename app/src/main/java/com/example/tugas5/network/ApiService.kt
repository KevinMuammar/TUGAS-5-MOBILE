package com.example.tugas5.network

import com.example.tugas5.model.LoginRequest
import com.example.tugas5.model.LoginResponse
import com.example.tugas5.model.LogoutResponse
import com.example.tugas5.model.PasienResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): PasienResponse

    @POST("logout")
    suspend fun logout(
        @Header("Authorization") token: String
    ): LogoutResponse
}

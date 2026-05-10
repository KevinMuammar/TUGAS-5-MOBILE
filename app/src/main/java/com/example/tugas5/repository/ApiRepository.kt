package com.example.tugas5.repository

import com.example.tugas5.model.LoginRequest
import com.example.tugas5.model.LoginResponse
import com.example.tugas5.model.LogoutResponse
import com.example.tugas5.model.PasienResponse
import com.example.tugas5.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

class ApiRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun login(email: String, password: String): Result<LoginResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.login(LoginRequest(email, password))
                if (response.success) {
                    Result.success(response)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: HttpException) {
                val message = if (e.code() == 422) {
                    "Akun tidak ditemukan"
                } else {
                    "Login gagal. Kode error: ${e.code()}"
                }
                Result.failure(Exception(message))
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getPasien(token: String): Result<PasienResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPasien(token)
                if (response.success) {
                    Result.success(response)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun logout(token: String): Result<LogoutResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.logout(token)
                if (response.success) {
                    Result.success(response)
                } else {
                    Result.failure(Exception(response.message))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}

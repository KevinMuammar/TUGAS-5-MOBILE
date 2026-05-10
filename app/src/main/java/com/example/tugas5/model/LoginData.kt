package com.example.tugas5.model

import com.google.gson.annotations.SerializedName

data class LoginData(
    @SerializedName("token")
    val token: String,
    @SerializedName("user")
    val user: User
)

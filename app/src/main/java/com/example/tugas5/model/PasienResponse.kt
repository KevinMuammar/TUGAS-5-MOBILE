package com.example.tugas5.model

import com.google.gson.annotations.SerializedName

data class PasienResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: List<Pasien>?
)

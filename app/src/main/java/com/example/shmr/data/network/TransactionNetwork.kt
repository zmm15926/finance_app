package com.example.shmr.data.network

import com.google.gson.annotations.SerializedName
import java.util.Date

data class TransactionNetwork(
    @SerializedName("id")
    val id: String,

    @SerializedName("amount")
    val amount: Double,

    @SerializedName("category")
    val category: String,

    @SerializedName("date")
    val date: String,

    @SerializedName("type")
    val type: String
)
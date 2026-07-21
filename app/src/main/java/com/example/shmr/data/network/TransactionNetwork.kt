package com.example.shmr.data.network

import com.google.gson.annotations.SerializedName
import java.util.Date

data class TransactionNetwork(
    @SerializedName("id")
    val id: String,

    @SerializedName("amount")
    val amount: Double,  // сумма может быть с копейками, поэтому Double

    @SerializedName("category")
    val category: String,  // категория: "Ремонт", "Авто", "Другое"

    @SerializedName("date")
    val date: String,  // дата транзакции

    @SerializedName("type")
    val type: String  // "expense" (расход) или "income" (доход)
)
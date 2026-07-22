package com.example.shmr.domain.models

import android.graphics.Color
import java.util.Date

data class Transaction(
    val id: String,
    val amount: Double,
    val category: String,
    val date: Date,
    val type: TransactionType
)

data class ExpenseUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val emoji: String,
    val type: TransactionType
) {
    val icon: String
        get() = emoji
}

data class IncomeUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val emoji: String,
    val type: TransactionType
) {
    val icon: String
        get() = emoji
}

data class AccountUiModel(
    val id: String,
    val name: String,
    val balance: String?=null,
    val description: String? = null,
    val emoji: String,
)

enum class TransactionType {
    EXPENSE,
    INCOME
}

data class CategoryBreakdown(
    val category: String,
    val amount: Double,
    val percent: Int
)

data class AnalyticsCategoryUiModel(
    val name: String,
    val amount: Double,
    val color: Color
)





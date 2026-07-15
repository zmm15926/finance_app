package com.example.shmr.domain

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

enum class TransactionType {
    FOOD, TRANSPORT, UTILITIES, ENTERTAINMENT, OTHER
}
data class ExpenseUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val icon: Int,
    val type: TransactionType
)

data class IncomeUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val icon: Int,
    val type: TransactionType
)

data class AccountUiModel(
    val id: String,
    val name: String,
    val balance: String,
    val icon: Int,
)


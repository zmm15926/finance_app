package com.example.shmr.presentation.expenses

import com.example.shmr.domain.models.ExpenseUiModel


sealed class ExpenseUiState {

    object Loading : ExpenseUiState()

    data class Content(
        val totalAmount: String,
        val expenses: List<ExpenseUiModel>
    ) : ExpenseUiState()

    object Empty : ExpenseUiState()

    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : ExpenseUiState()
}
package com.example.shmr.presentation.analytics

import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction

sealed class AnalyticsUiState {
    object Loading : AnalyticsUiState()
    data class Content(
        val total: String,
        val categoryBreakdown: List<CategoryBreakdown>,
        val transactions: List<Transaction>
    ) : AnalyticsUiState()
    object Empty : AnalyticsUiState()
    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : AnalyticsUiState()
}

data class CategoryBreakdown(
    val category: String,
    val amount: Double,
    val percent: Int
)
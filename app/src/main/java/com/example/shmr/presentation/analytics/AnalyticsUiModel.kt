package com.example.shmr.presentation.analytics

import androidx.compose.ui.graphics.Color

/**
 * UI-модели для отображения на экране аналитики.
 *
 * Требование: Нет использования сетевых моделей для отрисовки UI.
 * Все данные подготовлены в ViewModel.
 */
data class AnalyticsUiData(
    val total: String,
    val categoryBreakdown: List<CategoryBreakdownUi>,
    val transactions: List<TransactionUi>
)

data class CategoryBreakdownUi(
    val category: String,
    val percent: Int,
    val amountText: String,
    val color: Color
)

data class TransactionUi(
    val id: String,
    val category: String,
    val amount: String,
    val subtitle: String = "Джек"
)

data class AnalyticsFiltersUiModel(
    val type: String = "Расходы",
    val period: String = "20.01.2026 – 05.02.2026",
    val categories: String = "Ремонт, Авто",
    val account: String = "Все счета"
)

enum class AnalyticsBottomSheetType {
    NONE, TYPE, PERIOD, CATEGORIES, ACCOUNT, DETAILS
}
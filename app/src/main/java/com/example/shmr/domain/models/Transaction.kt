package com.example.shmr.domain.models

import android.graphics.Color
import java.util.Date

/**
 * Доменная модель транзакции.
 * Используется в аналитике.
 */
data class Transaction(
    val id: String,
    val amount: Double,
    val category: String,
    val date: Date,
    val type: TransactionType
)

/**
 * UI-модель для отображения расхода.
 *
 * ПОЧЕМУ ИСПОЛЬЗУЕМ ЭМОДЗИ?
 * - Ваш MockData использует эмодзи для иконок
 * - Это проще и не требует создания ресурсов
 * - Эмодзи работают на всех устройствах
 */
data class ExpenseUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val emoji: String,  // ← эмодзи для отображения
    val type: TransactionType
) {
    // 🔥 icon теперь просто возвращает эмодзи как строку
    // Но мы не используем его в UI, показываем напрямую emoji
    val icon: String
        get() = emoji
}

/**
 * UI-модель для отображения дохода.
 */
data class IncomeUiModel(
    val id: String,
    val title: String,
    val amountText: String,
    val emoji: String,  // ← эмодзи для отображения
    val type: TransactionType
) {
    val icon: String
        get() = emoji
}

/**
 * UI-модель для отображения счета.
 */
data class AccountUiModel(
    val id: String,
    val name: String,
    val balance: String,
    val emoji: String,  // ← эмодзи для отображения
) {
    val icon: String
        get() = emoji
}

/**
 * Тип транзакции.
 */
enum class TransactionType {
    EXPENSE,
    INCOME
}

/**
 * Модель для разбивки по категориям в аналитике.
 */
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




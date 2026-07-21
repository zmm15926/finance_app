package com.example.shmr.presentation.expenses

import com.example.shmr.domain.models.ExpenseUiModel

/**
 * Состояния экрана расходов.
 *
 * ПОЧЕМУ SEALED CLASS?
 * - Типобезопасное управление состояниями.
 * - Исключает невалидные комбинации (например, isLoading + data).
 * - Компилятор проверяет, что все состояния обработаны в when.
 */
sealed class ExpenseUiState {

    /**
     * Состояние загрузки.
     * Показываем индикатор прогресса.
     */
    object Loading : ExpenseUiState()

    /**
     * Состояние с данными.
     *
     * @param totalAmount - общая сумма расходов (уже отформатирована)
     * @param expenses - список расходов для отображения
     */
    data class Content(
        val totalAmount: String,
        val expenses: List<ExpenseUiModel>
    ) : ExpenseUiState()

    /**
     * Состояние "Нет данных".
     * Показываем сообщение, что расходов нет.
     */
    object Empty : ExpenseUiState()

    /**
     * Состояние ошибки.
     *
     * @param message - текст ошибки
     * @param retryAction - функция для повторной загрузки
     */
    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : ExpenseUiState()
}
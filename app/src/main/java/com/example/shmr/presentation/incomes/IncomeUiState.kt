package com.example.shmr.presentation.incomes

import com.example.shmr.domain.models.IncomeUiModel

/**
 * Состояния экрана доходов.
 *
 * ПОЧЕМУ SEALED CLASS?
 * - Типобезопасное управление состояниями.
 * - Исключает невалидные комбинации (например, isLoading + data).
 * - Компилятор проверяет, что все состояния обработаны в when.
 */
sealed class IncomeUiState {

    /**
     * Состояние загрузки.
     * Показываем индикатор прогресса.
     */
    object Loading : IncomeUiState()

    /**
     * Состояние с данными.
     *
     * @param totalAmount - общая сумма доходов (уже отформатирована)
     * @param incomes - список доходов для отображения
     */
    data class Content(
        val totalAmount: String,
        val incomes: List<IncomeUiModel>
    ) : IncomeUiState()

    /**
     * Состояние "Нет данных".
     * Показываем сообщение, что доходов нет.
     */
    object Empty : IncomeUiState()

    /**
     * Состояние ошибки.
     *
     * @param message - текст ошибки
     * @param retryAction - функция для повторной загрузки
     */
    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : IncomeUiState()
}
package com.example.shmr.presentation.accounts

import com.example.shmr.domain.models.AccountUiModel

/**
 * Состояния экрана счетов.
 *
 * ПОЧЕМУ SEALED CLASS?
 * - Типобезопасное управление состояниями.
 * - Исключает невалидные комбинации.
 * - Компилятор проверяет, что все состояния обработаны в when.
 */
sealed class AccountUiState {

    /**
     * Состояние загрузки.
     * Показываем индикатор прогресса.
     */
    object Loading : AccountUiState()

    /**
     * Состояние с данными.
     *
     * @param totalAmount - общий баланс всех счетов (уже отформатирован)
     * @param accounts - список счетов для отображения
     */
    data class Content(
        val totalAmount: String,
        val accounts: List<AccountUiModel>
    ) : AccountUiState()

    /**
     * Состояние "Нет данных".
     * Показываем сообщение, что счетов нет.
     */
    object Empty : AccountUiState()

    /**
     * Состояние ошибки.
     *
     * @param message - текст ошибки
     * @param retryAction - функция для повторной загрузки
     */
    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : AccountUiState()
}
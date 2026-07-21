package com.example.shmr.domain.models

import com.example.shmr.R
import kotlinx.coroutines.delay

object MockData {
    private val expenses  = listOf(
        ExpenseUiModel("1", "Покупка канцтоваров", "1 200 ₽", "✏️", TransactionType.EXPENSE),
        ExpenseUiModel("2", "Обед в кафе", "750 ₽", "☕", TransactionType.EXPENSE),
        ExpenseUiModel("3", "Топливо для машины", "2 300 ₽", "⛽", TransactionType.EXPENSE),
        ExpenseUiModel("4", "Подписка на сервис", "450 ₽", "📱", TransactionType.EXPENSE),
        ExpenseUiModel("5", "Ремонт техники", "5 800 ₽", "🔧", TransactionType.EXPENSE),
        ExpenseUiModel("6", "Покупка билетов", "3 200 ₽", "🎫", TransactionType.EXPENSE),
        ExpenseUiModel("7", "Оплата интернета", "800 ₽", "🌐", TransactionType.EXPENSE),
        ExpenseUiModel("8", "Магазин продуктов", "2 400 ₽", "🛒", TransactionType.EXPENSE)
    )

    private val incomes = listOf(
        IncomeUiModel("1", "Продажа старой мебели", "8 500 ₽", "🛋️", TransactionType.INCOME),
        IncomeUiModel("2", "Возврат налога", "15 000 ₽", "📋", TransactionType.INCOME),
        IncomeUiModel("3", "Премия за проект", "25 000 ₽", "💼", TransactionType.INCOME),
        IncomeUiModel("4", "Подработка фриланс", "13 450 ₽", "💻", TransactionType.INCOME),
        IncomeUiModel("5", "Сдача квартиры", "38 000 ₽", "🏠", TransactionType.INCOME),
        IncomeUiModel("6", "Кэшбэк на карту", "1 200 ₽", "💳", TransactionType.INCOME),
        IncomeUiModel("7", "Подарок от родителей", "5 000 ₽", "🎁", TransactionType.INCOME),

        )

    private val accounts = listOf(
        AccountUiModel("1", "Яндекс Pay", "123 322 ₽", "💳"),
        AccountUiModel("2", "Газпромбанк", "122 322 ₽", "🏦"),
        AccountUiModel("3", "Сбербанк", "122 322 ₽", "🏦")
    )
    suspend fun getExpenses(): List<ExpenseUiModel> {
        // Имитируем задержку сети (0.5 секунды)
        delay(500)
        return expenses
    }

    /**
     * Получить список доходов.
     */
    suspend fun getIncomes(): List<IncomeUiModel> {
        delay(500)
        return incomes
    }

    /**
     * Получить список счетов.
     */
    suspend fun getAccounts(): List<AccountUiModel> {
        delay(500)
        return accounts
    }

    /**
     * Получить все транзакции для аналитики.
     */
    suspend fun getTransactions(): List<Transaction> {
        delay(500)

        val allTransactions = mutableListOf<Transaction>()

        // Расходы -> Транзакции
        expenses.forEach { expense ->
            allTransactions.add(
                Transaction(
                    id = expense.id,
                    amount = expense.amountText.replace(" ", "").replace("₽", "").toDouble(),
                    category = expense.title,
                    date = getMockDate(),
                    type = TransactionType.EXPENSE
                )
            )
        }

        // Доходы -> Транзакции
        incomes.forEach { income ->
            allTransactions.add(
                Transaction(
                    id = income.id,
                    amount = income.amountText.replace(" ", "").replace("₽", "").toDouble(),
                    category = income.title,
                    date = getMockDate(),
                    type = TransactionType.INCOME
                )
            )
        }

        return allTransactions
    }

    /**
     * Вспомогательная функция для генерации дат.
     */
    private fun getMockDate(): java.util.Date {
        val calendar = java.util.Calendar.getInstance()
        val daysAgo = (1..30).random()
        calendar.add(java.util.Calendar.DAY_OF_YEAR, -daysAgo)
        return calendar.time
    }
}
package com.example.shmr.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.shmr.R
object MockData {
    val expenses  = listOf(
        ExpenseUiModel("1", "Покупка канцтоваров", "1 200 ₽", R.drawable.ic_pencil, TransactionType.UTILITIES),
        ExpenseUiModel("2", "Обед в кафе", "750 ₽", R.drawable.ic_coffee, TransactionType.FOOD),
        ExpenseUiModel("3", "Топливо для машины", "2 300 ₽", R.drawable.ic_gastation, TransactionType.TRANSPORT),
        ExpenseUiModel("4", "Подписка на сервис", "450 ₽", R.drawable.ic_smartphone, TransactionType.UTILITIES),
        ExpenseUiModel("5", "Ремонт техники", "5 800 ₽", R.drawable.ic_wrench, TransactionType.UTILITIES),
        ExpenseUiModel("6", "Покупка билетов", "3 200 ₽", R.drawable.ic_confirmation, TransactionType.ENTERTAINMENT),
        ExpenseUiModel("7", "Оплата интернета", "800 ₽", R.drawable.ic_public, TransactionType.UTILITIES),
        ExpenseUiModel("8", "Магазин продуктов", "2 400 ₽", R.drawable.ic_shopping, TransactionType.FOOD)
    )

    val incomes = listOf(
        IncomeUiModel("1", "Продажа старой мебели", "8 500 ₽", R.drawable.ic_sofa, TransactionType.UTILITIES),
        IncomeUiModel("2", "Возврат налога", "15 000 ₽", R.drawable.ic_tax, TransactionType.OTHER),
        IncomeUiModel("3", "Премия за проект", "25 000 ₽", R.drawable.ic_briefcase, TransactionType.OTHER),
        IncomeUiModel("4", "Подработка фриланс", "13 450 ₽", R.drawable.ic_laptop, TransactionType.OTHER),
        IncomeUiModel("5", "Сдача квартиры", "38 000 ₽", R.drawable.ic_house, TransactionType.UTILITIES),
        IncomeUiModel("6", "Кэшбэк на карту", "1 200 ₽", R.drawable.ic_card, TransactionType.OTHER),
        IncomeUiModel("7", "Подарок от родителей", "5 000 ₽", R.drawable.ic_gift, TransactionType.ENTERTAINMENT),

        )

    val accounts = listOf(
        AccountUiModel("1", "Яндекс Pay", "123 322 ₽", R.drawable.ic_card),
        AccountUiModel("2", "Газпромбанк", "122 322 ₽", R.drawable.ic_bank),
        AccountUiModel("3", "Сбербанк", "122 322 ₽", R.drawable.ic_bank)
    )
}

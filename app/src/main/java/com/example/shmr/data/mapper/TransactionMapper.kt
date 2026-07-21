package com.example.shmr.data.mapper

import com.example.shmr.data.network.TransactionNetwork
import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.TransactionType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class TransactionMapper @Inject constructor() {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    fun mapToDomain(network: TransactionNetwork): Transaction {
        val parsedDate: Date = try {
            dateFormat.parse(network.date) ?: Date()
        } catch (e: Exception) {
            Date()
        }
        return Transaction(
            id = network.id,
            amount = network.amount,
            category = network.category,
            date = parsedDate,
            type = when (network.type.lowercase()) {  // приводим к нижнему регистру для надёжности
                "expense" -> TransactionType.EXPENSE
                "income" -> TransactionType.INCOME
                else -> TransactionType.EXPENSE  // значение по умолчанию
            }
        )
    }
}



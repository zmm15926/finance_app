package com.example.shmr.data.repository

import com.example.shmr.data.network.ApiService
import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.TransactionType
import com.example.shmr.data.mapper.TransactionMapper
import java.text.SimpleDateFormat
import java.io.IOException
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val mapper: TransactionMapper
) : TransactionRepository {

    private val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    override suspend fun getTransactions(
        startDate: Date,
        endDate: Date,
        type: TransactionType?
    ): List<Transaction> {
        val typeParam = type?.name?.lowercase()
        val start = formatter.format(startDate)
        val end = formatter.format(endDate)
        return try {
            val networkList = api.getTransactions(start, end, typeParam)
            networkList.map { mapper.mapToDomain(it) }
        } catch (e: Exception) {
            throw IOException("Не удалось загрузить транзакции: ${e.message}", e)
        }

    }
}
package com.example.shmr.data.repository

import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.TransactionType
import java.util.Date

interface TransactionRepository {

    suspend fun getTransactions(
        startDate: Date,
        endDate: Date,
        type: TransactionType?
    ): List<Transaction>
}
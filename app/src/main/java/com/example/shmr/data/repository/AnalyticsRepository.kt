package com.example.shmr.data.repository

import com.example.shmr.domain.models.Transaction
import java.util.Date

interface AnalyticsRepository {
    suspend fun getTransactions(startDate: Date, endDate: Date): List<Transaction>
}
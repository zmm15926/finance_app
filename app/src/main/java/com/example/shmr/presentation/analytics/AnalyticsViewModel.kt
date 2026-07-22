package com.example.shmr.presentation.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.TransactionType
import com.example.shmr.domain.models.MockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow<AnalyticsUiState>(AnalyticsUiState.Loading)
    val state: StateFlow<AnalyticsUiState> = _state.asStateFlow()

    // 🔥 ИСПРАВЛЕНО: Используем backing property без явных геттеров
    private var _currentPeriod: Period = Period.THIS_MONTH
    private var _currentType: TransactionType? = null

    // Публичный доступ через функции (не геттеры)
    fun getCurrentPeriod(): Period = _currentPeriod
    fun getCurrentType(): TransactionType? = _currentType

    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    init {
        loadData()
    }

    fun loadData(period: Period = _currentPeriod, type: TransactionType? = _currentType) {
        _currentPeriod = period
        _currentType = type

        viewModelScope.launch {
            _state.value = AnalyticsUiState.Loading

            try {
                val transactions = MockData.getTransactions()

                val filtered = if (type != null) {
                    transactions.filter { it.type == type }
                } else {
                    transactions
                }

                if (filtered.isEmpty()) {
                    _state.value = AnalyticsUiState.Empty
                } else {
                    val sorted = filtered.sortedByDescending { it.date }
                    val total = sorted.sumOf { it.amount }
                    val breakdown = buildCategoryBreakdown(sorted)

                    _state.value = AnalyticsUiState.Content(
                        total = formatAmount(total),
                        categoryBreakdown = breakdown,
                        transactions = sorted
                    )
                }
            } catch (e: Exception) {
                _state.value = AnalyticsUiState.Error(
                    message = e.message ?: "Не удалось загрузить данные",
                    retryAction = { loadData(period, type) }
                )
            }
        }
    }

    private fun buildCategoryBreakdown(
        transactions: List<Transaction>
    ): List<CategoryBreakdown> {
        val grouped = transactions.groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.amount } }

        val totalAmount = grouped.values.sum()

        return grouped.map { (category, amount) ->
            CategoryBreakdown(
                category = category,
                amount = amount,
                percent = if (totalAmount > 0) ((amount / totalAmount) * 100).toInt() else 0
            )
        }.sortedByDescending { it.amount }
    }

    private fun formatAmount(amount: Double): String {
        return String.format(Locale.getDefault(), "%,.0f ₽", amount)
            .replace(',', ' ')
    }
}

enum class Period {
    THIS_MONTH,
    LAST_MONTH,
    CUSTOM
}
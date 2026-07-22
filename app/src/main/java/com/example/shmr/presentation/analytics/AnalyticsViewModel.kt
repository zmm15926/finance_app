package com.example.shmr.presentation.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shmr.data.repository.AnalyticsRepository
import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

/**
 * ViewModel для экрана аналитики.
 *
 * Требования:
 * - Вся бизнес-логика здесь, не в UI
 * - Сортировка от новых к старым
 * - Default период: начало текущего месяца до текущей даты
 * - Асинхронные запросы не на главном потоке
 */
@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val repository: AnalyticsRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AnalyticsUiState>(AnalyticsUiState.Loading)
    val state: StateFlow<AnalyticsUiState> = _state.asStateFlow()

    private var currentPeriod: Period = Period.THIS_MONTH
    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    init {
        loadData()
    }

    fun loadData(period: Period = currentPeriod) {
        currentPeriod = period
        viewModelScope.launch {
            _state.value = AnalyticsUiState.Loading
            try {
                val (startDate, endDate) = period.getDateRange()
                // Получение данных из сети через репозиторий
                val transactions = repository.getTransactions(startDate, endDate)

                if (transactions.isEmpty()) {
                    _state.value = AnalyticsUiState.Empty
                } else {
                    // Сортировка от новых к старым
                    val sorted = transactions.sortedByDescending { it.date }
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
                    message = e.message ?: "Ошибка загрузки данных",
                    retryAction = { loadData(period) }
                )
            }
        }
    }

    private fun buildCategoryBreakdown(transactions: List<Transaction>): List<CategoryBreakdown> {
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

    fun getCurrentPeriod(): Period = currentPeriod

    fun getFormattedPeriod(): String {
        val (start, end) = currentPeriod.getDateRange()
        return "${dateFormat.format(start)} – ${dateFormat.format(end)}"
    }
}

/**
 * Периоды для фильтрации.
 * Default: THIS_MONTH (от начала текущего месяца до текущей даты)
 */
enum class Period {
    THIS_MONTH, LAST_MONTH, CUSTOM;

    fun getDateRange(): Pair<Date, Date> {
        val calendar = Calendar.getInstance()
        return when (this) {
            THIS_MONTH -> {
                val start = calendar.apply {
                    set(Calendar.DAY_OF_MONTH, 1)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }.time
                start to Date()
            }
            LAST_MONTH -> {
                val start = calendar.apply {
                    add(Calendar.MONTH, -1)
                    set(Calendar.DAY_OF_MONTH, 1)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }.time
                val end = calendar.apply {
                    set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
                    set(Calendar.HOUR_OF_DAY, 23)
                    set(Calendar.MINUTE, 59)
                    set(Calendar.SECOND, 59)
                    set(Calendar.MILLISECOND, 999)
                }.time
                start to end
            }
            CUSTOM -> {
                // TODO: реализовать выбор произвольных дат
                Date() to Date()
            }
        }
    }
}
package com.example.shmr.presentation.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shmr.domain.models.ExpenseUiModel
import com.example.shmr.domain.models.MockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    // TODO: добавить репозиторий, когда будет готов
    // private val repository: ExpenseRepository
) : ViewModel() {

    private val _state = MutableStateFlow<ExpenseUiState>(ExpenseUiState.Loading)
    val state: StateFlow<ExpenseUiState> = _state.asStateFlow()

    private var currentPeriod: Period = Period.THIS_MONTH

    private var currentCategory: String? = null

    init {
        loadExpenses()
    }
    fun loadExpenses(
        period: Period = currentPeriod,
        category: String? = currentCategory
    ) {
        currentPeriod = period
        currentCategory = category

        viewModelScope.launch {
            _state.value = ExpenseUiState.Loading

            try {
                val expenses = MockData.getExpenses()
                val filteredExpenses = if (category != null) {
                    expenses.filter { it.title.contains(category, ignoreCase = true) }
                } else {
                    expenses
                }
                if (filteredExpenses.isEmpty()) {
                    _state.value = ExpenseUiState.Empty
                } else {
                    val total = filteredExpenses.sumOf {
                        it.amountText
                            .replace(" ", "")
                            .replace("₽", "")
                            .toDoubleOrNull() ?: 0.0
                    }

                    val formattedTotal = String.format("%,.0f ₽", total)
                        .replace(',', ' ')

                    _state.value = ExpenseUiState.Content(
                        totalAmount = formattedTotal,
                        expenses = filteredExpenses
                    )
                }
            } catch (e: Exception) {
                _state.value = ExpenseUiState.Error(
                    message = e.message ?: "Не удалось загрузить расходы",
                    retryAction = { loadExpenses(period, category) }
                )
            }
        }
    }

    fun setPeriod(period: Period) {
        loadExpenses(period, currentCategory)
    }

    fun setCategory(category: String?) {
        loadExpenses(currentPeriod, category)
    }

    fun getCurrentPeriod(): Period = currentPeriod

    fun getCurrentCategory(): String? = currentCategory
}

enum class Period {
    THIS_MONTH,
    LAST_MONTH,
    THIS_WEEK,
    CUSTOM;

    fun getDisplayName(): String {
        return when (this) {
            THIS_MONTH -> "Этот месяц"
            LAST_MONTH -> "Прошлый месяц"
            THIS_WEEK -> "Эта неделя"
            CUSTOM -> "Произвольно"
        }
    }
}
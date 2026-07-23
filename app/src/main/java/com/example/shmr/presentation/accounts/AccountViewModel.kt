package com.example.shmr.presentation.accounts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shmr.domain.models.AccountUiModel
import com.example.shmr.domain.models.MockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    // private val repository: AccountRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AccountUiState>(AccountUiState.Loading)
    val state: StateFlow<AccountUiState> = _state.asStateFlow()

    private var currentPeriod: Period = Period.THIS_MONTH

    private var currentCurrency: String? = null

    init {
        loadAccounts()
    }
    fun loadAccounts(
        period: Period = currentPeriod,
        currency: String? = currentCurrency
    ) {
        currentPeriod = period
        currentCurrency = currency
        viewModelScope.launch {
            _state.value = AccountUiState.Loading

            try {
                val accounts = MockData.getAccounts()

                val filteredAccounts = if (currency != null) {
                    accounts.filter { it.name.contains(currency, ignoreCase = true) }
                } else {
                    accounts
                }

                if (filteredAccounts.isEmpty()) {
                    _state.value = AccountUiState.Empty
                } else {
                    val total = filteredAccounts.sumOf {
                        it.balance
                            ?.replace(" ", "")
                            ?.replace("₽", "")
                            ?.toDoubleOrNull() ?: 0.0
                    }

                    val formattedTotal = String.format("%,.0f ₽", total)
                        .replace(',', ' ')

                    _state.value = AccountUiState.Content(
                        totalAmount = formattedTotal,
                        accounts = filteredAccounts
                    )
                }
            } catch (e: Exception) {
                _state.value = AccountUiState.Error(
                    message = e.message ?: "Не удалось загрузить счета",
                    retryAction = { loadAccounts(period, currency) }
                )
            }
        }
    }

    fun setPeriod(period: Period) {
        loadAccounts(period, currentCurrency)
    }

    fun setCurrency(currency: String?) {
        loadAccounts(currentPeriod, currency)
    }

    fun getCurrentPeriod(): Period = currentPeriod

    fun getCurrentCurrency(): String? = currentCurrency
}

enum class Period {
    ALL_TIME,
    THIS_MONTH,
    LAST_MONTH,
    THIS_WEEK;

    fun getDisplayName(): String {
        return when (this) {
            ALL_TIME -> "За всё время"
            THIS_MONTH -> "Этот месяц"
            LAST_MONTH -> "Прошлый месяц"
            THIS_WEEK -> "Эта неделя"
        }
    }
}
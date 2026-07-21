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

/**
 * ViewModel для экрана счетов.
 *
 * ПОЧЕМУ @HiltViewModel?
 * - Позволяет Hilt внедрять зависимости в конструктор.
 * - Используем hiltViewModel() в Compose для создания экземпляра.
 * - ViewModel переживает повороты экрана.
 *
 * ПОЧЕМУ viewModelScope?
 * - CoroutineScope, привязанный к жизненному циклу ViewModel.
 * - Все корутины автоматически отменяются при уничтожении ViewModel.
 * - Предотвращает утечки памяти.
 */
@HiltViewModel
class AccountViewModel @Inject constructor(
    // TODO: добавить репозиторий, когда будет готов
    // private val repository: AccountRepository
) : ViewModel() {

    /**
     * Поток состояния экрана.
     * Начинаем с состояния загрузки.
     */
    private val _state = MutableStateFlow<AccountUiState>(AccountUiState.Loading)
    val state: StateFlow<AccountUiState> = _state.asStateFlow()

    /**
     * Текущий выбранный период (для фильтрации).
     * По умолчанию - текущий месяц.
     */
    private var currentPeriod: Period = Period.THIS_MONTH

    /**
     * Текущая выбранная валюта.
     * null = все валюты.
     */
    private var currentCurrency: String? = null

    /**
     * Блок инициализации.
     * Выполняется сразу после создания ViewModel.
     * Автоматически загружаем данные.
     */
    init {
        loadAccounts()
    }

    /**
     * Загружает счета с учётом текущих фильтров.
     *
     * @param period - период (по умолчанию текущий)
     * @param currency - валюта (по умолчанию null = все)
     *
     * ПОЧЕМУ ЭТА ФУНКЦИЯ НЕ SUSPEND?
     * - Она запускает корутину внутри, но сама не блокирует поток.
     * - Вызывается из UI (при смене фильтров) или из init.
     *
     * ПОЧЕМУ viewModelScope.launch?
     * - Запускает корутину в скоупе ViewModel.
     * - Все suspend-вызовы выполняются внутри этой корутины.
     */
    fun loadAccounts(
        period: Period = currentPeriod,
        currency: String? = currentCurrency
    ) {
        // Сохраняем выбранные фильтры
        currentPeriod = period
        currentCurrency = currency

        // Запускаем асинхронную загрузку
        viewModelScope.launch {
            // ШАГ 1: Устанавливаем состояние "Загрузка"
            // Показываем индикатор прогресса пользователю
            _state.value = AccountUiState.Loading

            try {
                // ШАГ 2: Получаем данные
                // ПОКА используем моковые данные из MockData
                // В будущем здесь будет вызов репозитория:
                // val accounts = repository.getAccounts(period, currency)
                val accounts = MockData.getAccounts()

                // ШАГ 3: Фильтруем по валюте (если выбрана)
                val filteredAccounts = if (currency != null) {
                    accounts.filter { it.name.contains(currency, ignoreCase = true) }
                } else {
                    accounts
                }

                // ШАГ 4: Обрабатываем результат
                if (filteredAccounts.isEmpty()) {
                    // Нет данных -> показываем Empty состояние
                    _state.value = AccountUiState.Empty
                } else {
                    // ШАГ 5: Вычисляем общий баланс
                    // Парсим строки вида "123 322 ₽" в числа
                    val total = filteredAccounts.sumOf {
                        it.balance
                            .replace(" ", "")      // убираем пробелы
                            .replace("₽", "")      // убираем знак рубля
                            .toDoubleOrNull() ?: 0.0  // преобразуем в Double
                    }

                    // Форматируем сумму с разделителями тысяч
                    val formattedTotal = String.format("%,.0f ₽", total)
                        .replace(',', ' ')  // заменяем запятую на пробел

                    // ШАГ 6: Устанавливаем состояние Content с данными
                    _state.value = AccountUiState.Content(
                        totalAmount = formattedTotal,
                        accounts = filteredAccounts
                    )
                }
            } catch (e: Exception) {
                // ШАГ 7: Обработка ошибок
                // Показываем сообщение об ошибке и кнопку "Повторить"
                _state.value = AccountUiState.Error(
                    message = e.message ?: "Не удалось загрузить счета",
                    retryAction = { loadAccounts(period, currency) }
                )
            }
        }
    }

    /**
     * Обновляет период и перезагружает данные.
     *
     * @param period - новый период
     *
     * ПОЧЕМУ ВЫЗЫВАЕМ loadAccounts?
     * - Просто передаём новый период в функцию загрузки.
     * - Сохраняем текущую валюту.
     */
    fun setPeriod(period: Period) {
        loadAccounts(period, currentCurrency)
    }

    /**
     * Обновляет валюту и перезагружает данные.
     *
     * @param currency - новая валюта (null = все)
     */
    fun setCurrency(currency: String?) {
        loadAccounts(currentPeriod, currency)
    }

    /**
     * Возвращает текущий выбранный период.
     */
    fun getCurrentPeriod(): Period = currentPeriod

    /**
     * Возвращает текущую выбранную валюту.
     */
    fun getCurrentCurrency(): String? = currentCurrency
}

/**
 * Перечисление периодов для фильтрации счетов.
 *
 * ПОЧЕМУ ENUM?
 * - Ограниченное количество вариантов.
 * - Безопасность типов.
 * - Удобно использовать в when.
 */
enum class Period {
    ALL_TIME,      // все время
    THIS_MONTH,    // текущий месяц
    LAST_MONTH,    // прошлый месяц
    THIS_WEEK;     // текущая неделя

    /**
     * Возвращает текстовое представление периода.
     * Используется для отображения в UI.
     */
    fun getDisplayName(): String {
        return when (this) {
            ALL_TIME -> "За всё время"
            THIS_MONTH -> "Этот месяц"
            LAST_MONTH -> "Прошлый месяц"
            THIS_WEEK -> "Эта неделя"
        }
    }
}
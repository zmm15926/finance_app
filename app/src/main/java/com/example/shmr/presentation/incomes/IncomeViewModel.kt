package com.example.shmr.presentation.incomes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shmr.domain.models.IncomeUiModel
import com.example.shmr.domain.models.MockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel для экрана доходов.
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
 *
 * ПОЧЕМУ StateFlow?
 * - Горячий поток, всегда хранит последнее значение.
 * - Отлично работает с Compose через collectAsStateWithLifecycle().
 * - _state - приватный (Mutable), state - публичный (только чтение).
 */
@HiltViewModel
class IncomeViewModel @Inject constructor(
    // TODO: добавить репозиторий, когда будет готов
    // private val repository: IncomeRepository
) : ViewModel() {

    /**
     * Поток состояния экрана.
     * Начинаем с состояния загрузки.
     */
    private val _state = MutableStateFlow<IncomeUiState>(IncomeUiState.Loading)
    val state: StateFlow<IncomeUiState> = _state.asStateFlow()

    /**
     * Текущий выбранный период (для фильтрации).
     * По умолчанию - текущий месяц.
     */
    private var currentPeriod: Period = Period.THIS_MONTH

    /**
     * Текущий выбранный фильтр категорий.
     * null = все категории.
     */
    private var currentCategory: String? = null

    /**
     * Блок инициализации.
     * Выполняется сразу после создания ViewModel.
     * Автоматически загружаем данные.
     */
    init {
        loadIncomes()
    }

    /**
     * Загружает доходы с учётом текущих фильтров.
     *
     * @param period - период (по умолчанию текущий)
     * @param category - категория (по умолчанию null = все)
     *
     * ПОЧЕМУ ЭТА ФУНКЦИЯ НЕ SUSPEND?
     * - Она запускает корутину внутри, но сама не блокирует поток.
     * - Вызывается из UI (при смене фильтров) или из init.
     *
     * ПОЧЕМУ viewModelScope.launch?
     * - Запускает корутину в скоупе ViewModel.
     * - Все suspend-вызовы выполняются внутри этой корутины.
     */
    fun loadIncomes(
        period: Period = currentPeriod,
        category: String? = currentCategory
    ) {
        // Сохраняем выбранные фильтры
        currentPeriod = period
        currentCategory = category

        // Запускаем асинхронную загрузку
        viewModelScope.launch {
            // ШАГ 1: Устанавливаем состояние "Загрузка"
            // Показываем индикатор прогресса пользователю
            _state.value = IncomeUiState.Loading

            try {
                // ШАГ 2: Получаем данные
                // ПОКА используем моковые данные из MockData
                // В будущем здесь будет вызов репозитория:
                // val incomes = repository.getIncomes(period, category)
                val incomes = MockData.getIncomes()

                // ШАГ 3: Фильтруем по категории (если выбрана)
                val filteredIncomes = if (category != null) {
                    incomes.filter { it.title.contains(category, ignoreCase = true) }
                } else {
                    incomes
                }

                // ШАГ 4: Обрабатываем результат
                if (filteredIncomes.isEmpty()) {
                    // Нет данных -> показываем Empty состояние
                    _state.value = IncomeUiState.Empty
                } else {
                    // ШАГ 5: Вычисляем общую сумму
                    // Парсим строки вида "1 200 ₽" в числа
                    val total = filteredIncomes.sumOf {
                        it.amountText
                            .replace(" ", "")      // убираем пробелы
                            .replace("₽", "")      // убираем знак рубля
                            .toDoubleOrNull() ?: 0.0  // преобразуем в Double
                    }

                    // Форматируем сумму с разделителями тысяч
                    val formattedTotal = String.format("%,.0f ₽", total)
                        .replace(',', ' ')  // заменяем запятую на пробел

                    // ШАГ 6: Устанавливаем состояние Content с данными
                    _state.value = IncomeUiState.Content(
                        totalAmount = formattedTotal,
                        incomes = filteredIncomes
                    )
                }
            } catch (e: Exception) {
                // ШАГ 7: Обработка ошибок
                // Показываем сообщение об ошибке и кнопку "Повторить"
                _state.value = IncomeUiState.Error(
                    message = e.message ?: "Не удалось загрузить доходы",
                    retryAction = { loadIncomes(period, category) }
                )
            }
        }
    }

    /**
     * Обновляет период и перезагружает данные.
     *
     * @param period - новый период
     *
     * ПОЧЕМУ ВЫЗЫВАЕМ loadIncomes?
     * - Просто передаём новый период в функцию загрузки.
     * - Сохраняем текущую категорию.
     */
    fun setPeriod(period: Period) {
        loadIncomes(period, currentCategory)
    }

    /**
     * Обновляет категорию и перезагружает данные.
     *
     * @param category - новая категория (null = все)
     */
    fun setCategory(category: String?) {
        loadIncomes(currentPeriod, category)
    }

    /**
     * Возвращает текущий выбранный период.
     */
    fun getCurrentPeriod(): Period = currentPeriod

    /**
     * Возвращает текущую выбранную категорию.
     */
    fun getCurrentCategory(): String? = currentCategory
}

/**
 * Перечисление периодов для фильтрации.
 *
 * ПОЧЕМУ ENUM?
 * - Ограниченное количество вариантов.
 * - Безопасность типов.
 * - Удобно использовать в when.
 */
enum class Period {
    THIS_MONTH,   // текущий месяц
    LAST_MONTH,   // прошлый месяц
    THIS_WEEK,    // текущая неделя
    CUSTOM;       // произвольный период

    /**
     * Возвращает текстовое представление периода.
     * Используется для отображения в UI.
     */
    fun getDisplayName(): String {
        return when (this) {
            THIS_MONTH -> "Этот месяц"
            LAST_MONTH -> "Прошлый месяц"
            THIS_WEEK -> "Эта неделя"
            CUSTOM -> "Произвольно"
        }
    }
}
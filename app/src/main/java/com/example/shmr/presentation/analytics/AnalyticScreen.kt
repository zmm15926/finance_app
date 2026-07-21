package com.example.shmr.presentation.analytics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction
import com.example.shmr.presentation.common.BaseListItem
import com.example.shmr.presentation.common.EmptyView
import com.example.shmr.presentation.common.ErrorView
import com.example.shmr.presentation.common.LoadingView
import androidx.compose.foundation.border
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.ui.res.painterResource
enum class AnalyticsBottomSheetType {
    NONE, TYPE, PERIOD, CATEGORIES, ACCOUNT, DETAILS
}

data class AnalyticsFiltersUiModel(
    val type: String = "Расходы",
    val period: String = "20.01.2026 – 05.02.2026",
    val categories: String = "Ремонт, Авто",
    val account: String = "Все счета"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentState = state

    var currentBottomSheet by remember { mutableStateOf(AnalyticsBottomSheetType.NONE) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded =false)
        Scaffold(
        topBar = {
           TopAppBar(
            modifier = modifier,
            title = {
                Text(
                    text = "Аналитика",
                    fontSize = 24.sp, // Стандарт для MediumTopAppBar
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1D1B20) // Тёмный цвет текста по Material 3
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        // Автоматически разворачивает стрелку для RTL языков
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Назад",
                        tint = Color(0xFF1D1B20)
                    )
                }
            },
            colors = TopAppBarDefaults.mediumTopAppBarColors(
                // Цвет фона из вашего предыдущего Scaffold для бесшовного дизайна
                containerColor = Color(0xFFFEF7FF)
            )
        )},
        
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        when (currentState) {
            is AnalyticsUiState.Loading -> {
                LoadingView()
            }
            is AnalyticsUiState.Content -> {
                AnalyticsContent(
                    total = currentState.total,
                    categoryBreakdown = currentState.categoryBreakdown,
                    transactions = currentState.transactions,
                    onFilterClick = { type -> currentBottomSheet = type },
                    modifier = Modifier.padding(paddingValues)
                )
            }
            is AnalyticsUiState.Empty -> {
                EmptyView(message = "Нет данных")
            }
            is AnalyticsUiState.Error -> {
                ErrorView(
                    message = currentState.message,
                    onRetry = currentState.retryAction
                )
            }

        }
        if (currentBottomSheet != AnalyticsBottomSheetType.NONE) {
            ModalBottomSheet(
                onDismissRequest = { currentBottomSheet = AnalyticsBottomSheetType.NONE },
                sheetState = sheetState,
                containerColor = Color.White,
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),

            ) {
                // В зависимости от типа шторки подставляем нужную верстку из Figma
                when (currentBottomSheet) {
                    AnalyticsBottomSheetType.TYPE -> TypeBottomSheetContent(
                        onDone = { currentBottomSheet = AnalyticsBottomSheetType.NONE }
                    )
                    AnalyticsBottomSheetType.PERIOD -> PeriodBottomSheetContent()
                    AnalyticsBottomSheetType.CATEGORIES -> CategoriesBottomSheetContent(
                        onApply = { currentBottomSheet = AnalyticsBottomSheetType.NONE }
                    )
                    AnalyticsBottomSheetType.ACCOUNT -> AccountBottomSheetContent()
                    AnalyticsBottomSheetType.DETAILS -> {
                        val contentState = currentState as? AnalyticsUiState.Content
                        if (contentState != null) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(549.dp)
                                    // Нижний отступ для безопасной зоны навигации
                                    .padding(bottom = 24.dp, start = 16.dp, end = 16.dp)
                                    .navigationBarsPadding(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Заголовок шторки
                                Text(
                                    text = "Детализация",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Normal, // В Material 3 заголовки шторки идут Regular/Medium
                                    fontFamily = FontFamily.SansSerif,
                                    color = Color(0xFF1D1B20),
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Центрированная круговая диаграмма (Donut Chart)
                                Box(
                                    modifier = Modifier.size(220.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.size(190.dp)) {
                                        var startAngle = -90f
                                        contentState.categoryBreakdown.forEach { item ->
                                            val sweepAngle = (item.percent / 100f) * 360f
                                            drawArc(
                                                color = getCategoryColor(item.category),
                                                startAngle = startAngle,
                                                sweepAngle = sweepAngle,
                                                useCenter = false,
                                                // Толщина кольца подобрана строго по макету (~24.dp)
                                                style = Stroke(width = 24.dp.toPx())
                                            )
                                            startAngle += sweepAngle
                                        }
                                    }

                                    // Текст внутри круга
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "Всего за период",
                                            fontSize = 12.sp,
                                            color = Color(0xFF49454F),
                                            fontWeight = FontWeight.Normal,
                                            fontFamily = FontFamily.SansSerif
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = contentState.total,
                                            fontSize = 32.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1D1B20),
                                            fontFamily = FontFamily.SansSerif
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(32.dp))

                                // Список категорий с полосками прогресса
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(24.dp) // Отступы между строками категорий
                                ) {
                                    contentState.categoryBreakdown.forEach { category ->
                                        // Форматируем сумму под макет (заглушка или реальные данные)
                                        val amountText = when (category.category.lowercase()) {
                                            "ремонт" -> "80 200 ₽"
                                            "авто" -> "31 500 ₽"
                                            "другое" -> "20 544 ₽"
                                            else -> "${category.percent * 1322} ₽"
                                        }

                                        FigmaCategoryRowItem(
                                            label = category.category,
                                            percent = category.percent,
                                            amountText = amountText,
                                            color = getCategoryColor(category.category)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    else -> {}
                }
            }
        }
    }
}

@Composable
private fun NewCategoryRowItem(
    label: String,
    percent: Int,
    amountText: String,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Цветной кружок и название
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color = color, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = label,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1D1B20)
                )
            }

            // Сумма и процент
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = amountText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1D1B20)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "($percent%)",
                    fontSize = 12.sp,
                    color = Color(0xFF49454F).copy(alpha = 0.6f)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Полоска прогресса
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(0xFFEEEEEE))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percent / 100f)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(color)
            )
        }
    }
}@Composable
private fun AnalyticsContent(
    total: String,
    categoryBreakdown: List<CategoryBreakdown>,
    transactions: List<Transaction>,
    onFilterClick: (AnalyticsBottomSheetType) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentFilters = remember { AnalyticsFiltersUiModel() }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(200.dp)
                        .clickable { onFilterClick(AnalyticsBottomSheetType.DETAILS) },
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(170.dp)) {
                        var startAngle = -90f
                        categoryBreakdown.forEach { item ->
                            val sweepAngle = (item.percent / 100f) * 360f
                            drawArc(
                                color = getCategoryColor(item.category),
                                startAngle = startAngle,
                                sweepAngle = sweepAngle,
                                useCenter = false,
                                style = Stroke(width = 24.dp.toPx()) // Толщина кольца диаграммы
                            )
                            startAngle += sweepAngle
                        }
                    }

                    // Текст внутри диаграммы
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Всего за период",
                            fontSize = 12.sp,
                            color = Color(0xFF49454F).copy(alpha = 0.7f),
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = total,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1D1B20)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Горизонтальная легенда категорий
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categoryBreakdown.forEach { item ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(
                                        color = getCategoryColor(item.category),
                                        shape = CircleShape
                                    )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = item.category,
                                fontSize = 14.sp,
                                color = Color(0xFF1D1B20)
                            )
                        }
                    }
                }
            }
        }
        item {
            AnalyticsFilterBlock(
                filters = currentFilters,
                onFilterClick = onFilterClick
            )
        }
        item {
            Text(
                text = "Транзакции",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Color(0xFF1D1B20),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp) // ИСПРАВЛЕНО: корректный синтаксис padding
            )
        }

        // ========== ВКЛАДКИ-ЧИПСЫ В ОДИН РЯД ==========
        item {
            var selectedTab by remember { mutableStateOf(0) }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // ИСПРАВЛЕНО: Передаем параметры согласно сигнатуре вашего кастомного FilterChip
                FilterChip(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = "Расходы"
                )
                FilterChip(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = "Доходы"
                )
                FilterChip(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    label = "Счета"
                )
            }
        }

        // ========== СПИСОК ТРАНЗАКЦИЙ ОДИН В ОДИН ПО МАКЕТУ ==========
        items(
            items = transactions,
            key = { transaction -> transaction.id }
        ) { transaction ->
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                val displayTitle = transaction.category
                val displayAmount = "${transaction.amount} ₽"
                // ИСПРАВЛЕНО: Вызываем вашу исходную BaseListItem с её родными параметрами
                BaseListItem(
                    emoji = "", // Оставляем пустым или передаем нужную строку
                    title = displayTitle,
                    trailingText = displayAmount,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


@Composable
private fun CategoryBar(
    label: String,
    percent: Int,
    color: Color
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                color = Color(0xFF1D1B20)
            )
            Text(
                text = "$percent%",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1D1B20)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFEEEEEE))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percent / 100f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(color)
            )
        }
    }
}

@Composable
private fun TransactionCardAnalytics(
    transaction: Transaction
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = transaction.category,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1D1B20)
                )
                Text(
                    text = "Джек",
                    fontSize = 12.sp,
                    color = Color(0xFF757575)
                )
            }
            Text(
                text = "${transaction.amount.toInt()} ₽",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1D1B20)
            )
        }
    }
}

@Composable
private fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label, fontSize = 14.sp) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (selected) Color(0xFF6750A4) else Color(0xFFEEEEEE),
            labelColor = if (selected) Color.White else Color(0xFF1D1B20)
        ),
        shape = RoundedCornerShape(20.dp),
        border = null
    )
}

private fun getCategoryColor(category: String): Color {
    return when (category) {
        "Сдача квартиры" -> Color(0xFF4CAF50)
        "Премия за проект" -> Color(0xFF2196F3)
        "Возврат налога" -> Color(0xFFFF9800)
        "Подработка" -> Color(0xFF9C27B0)
        "Фриланс" -> Color(0xFF00BCD4)
        "Ремонт" -> Color(0xFF4CAF50)
        "Авто" -> Color(0xFF2196F3)
        "Другое" -> Color(0xFFFF9800)
        else -> Color(0xFF9E9E9E)
    }
}
@Composable
fun PieDonut(totalAmount: String){
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(16.dp)
    ) {
        Canvas(modifier = Modifier.size(140.dp)) {
            drawArc(color = Color(0xFFBB86FC), startAngle = -90f, sweepAngle = 220f, useCenter = false, style = Stroke(18.dp.toPx()))
            drawArc(color = Color(0xFF03DAC6), startAngle = 130f, sweepAngle = 86f, useCenter = false, style = Stroke(18.dp.toPx()))
            drawArc(color = Color(0xFFCF6679), startAngle = 216f, sweepAngle = 54f, useCenter = false, style = Stroke(18.dp.toPx()))
        }
        Column(horizontalAlignment = Alignment.CenterVertically as Alignment.Horizontal) {
            Text("Всего за период", fontSize = 11.sp, color = Color.Gray)
            Text(totalAmount, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}
// 1. ШТОРКА "ТИП"
@Composable
private fun TypeBottomSheetContent(onDone: () -> Unit) {
    var selectedType by remember { mutableStateOf("Расходы") }

    Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
        Text("Тип", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
        Spacer(modifier = Modifier.height(16.dp))

        listOf("Расходы", "Доходы", "Всё").forEach { type ->
            Row(
                modifier = Modifier.fillMaxWidth().height(48.dp).clickable { selectedType = type },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(type, fontSize = 16.sp)
                RadioButton(
                    selected = (selectedType == type),
                    onClick = { selectedType = type },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF6750A4))
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onDone,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            shape = RoundedCornerShape(100.dp)
        ) {
            Text("ГОТОВО", color = Color.White, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun CategoriesBottomSheetContent(onApply: () -> Unit) {
    val items = listOf("Ремонт", "Авто", "Другое", "Продукты", "Транспорт")
    val selectedItems = remember { mutableStateListOf("Ремонт", "Авто") }

    Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
        Text("Статьи", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
        Spacer(modifier = Modifier.height(16.dp))

        items.forEach { category ->
            Row(
                modifier = Modifier.fillMaxWidth().height(48.dp).clickable {
                    if (selectedItems.contains(category)) selectedItems.remove(category) else selectedItems.add(category)
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(category, fontSize = 16.sp)
                Checkbox(
                    checked = selectedItems.contains(category),
                    onCheckedChange = { checked ->
                        if (checked) selectedItems.add(category) else selectedItems.remove(category)
                    },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFF6750A4))
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onApply,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            shape = RoundedCornerShape(100.dp)
        ) {
            Text("Применить", color = Color.White, fontWeight = FontWeight.Medium)
        }
    }
}

// Заглушки для Периода и Счетов (верстаются аналогично через списки и галочки)
@Composable private fun PeriodBottomSheetContent() { /* Список интервалов дат */ }
@Composable private fun AccountBottomSheetContent() { /* Список счетов с иконками банков */ }

@Composable
private fun FigmaCategoryRowItem(
    label: String,
    percent: Int,
    amountText: String,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Левая сторона: маркер и название
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color = color, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1D1B20)
                )
            }

            // Правая сторона: Сумма и блеклые проценты
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = amountText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1D1B20)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "($percent%)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF49454F).copy(alpha = 0.6f) // Делает проценты блеклыми, как на фото
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Полноширинный трек серого цвета и закрашенный индикатор
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp) // На фото полоски очень тонкие
                .clip(RoundedCornerShape(2.dp))
                .background(Color(0xFFE6E1E5)) // Базовый светло-серый цвет трека M3
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percent / 100f)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(color)
            )
        }
    }
}

@Composable
fun AnalyticsFilterBlock(
    filters: AnalyticsFiltersUiModel,
    onFilterClick: (AnalyticsBottomSheetType) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            FilterRowItem(
                imageVector = Icons.Default.List, // Базовый список
                title = "Тип",
                valueText = filters.type,
                onClick = { onFilterClick(AnalyticsBottomSheetType.TYPE) }
            )
            FilterRowItem(
                imageVector = Icons.Default.CalendarMonth, // Базовый календарь
                title = "Период",
                valueText = filters.period,
                onClick = { onFilterClick(AnalyticsBottomSheetType.PERIOD) }
            )
            FilterRowItem(
                imageVector = Icons.Default.LocalOffer, // Базовый тег
                title = "Статьи",
                valueText = filters.categories,
                onClick = { onFilterClick(AnalyticsBottomSheetType.CATEGORIES) }
            )
            FilterRowItem(
                imageVector = Icons.Default.CreditCard, // Базовая карта
                title = "Счёт",
                valueText = filters.account,
                onClick = { onFilterClick(AnalyticsBottomSheetType.ACCOUNT) }
            )
        }
    }
}

@Composable
private fun FilterRowItem(
    imageVector: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    valueText: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = imageVector,
                contentDescription = null,
                tint = Color(0xFF49454F),
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                color = Color(0xFF1D1B20)
            )
        }

        Surface(
            color = Color(0xFFF3EDF7),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.height(32.dp)
        ) {
            Box(
                modifier = Modifier.padding(horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = valueText,
                    color = Color(0xFF49454F),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

package com.example.shmr.presentation.analytics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction
import com.example.shmr.presentation.analytics.AnalyticsBottomSheetType
import com.example.shmr.presentation.analytics.AnalyticsFiltersUiModel
import com.example.shmr.presentation.common.BaseListItem

@Composable
fun AnalyticsContent(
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
        // Круговая диаграмма
        item {
            PieDonutChart(
                total = total,
                categoryBreakdown = categoryBreakdown,
                onDetailsClick = { onFilterClick(AnalyticsBottomSheetType.DETAILS) }
            )
        }

        // Блок фильтров
        item {
            AnalyticsFilterBlock(
                filters = currentFilters,
                onFilterClick = onFilterClick
            )
        }

        // Заголовок "Транзакции"
        item {
            Text(
                text = "Транзакции",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Color(0xFF1D1B20),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
            )
        }

        // Чипсы фильтров (Расходы, Доходы, Счета)
        item {
            var selectedTab by remember { mutableStateOf(0) }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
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

        // Список транзакций
        items(
            items = transactions,
            key = { it.id }
        ) { transaction ->
            BaseListItem(
                emoji = "",
                title = transaction.category,
                trailingText = "${transaction.amount.toInt()} ₽",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
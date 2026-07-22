package com.example.shmr.presentation.analytics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.domain.models.CategoryBreakdown
import com.example.shmr.domain.models.Transaction
import com.example.shmr.domain.models.TransactionType
import com.example.shmr.presentation.analytics.components.CategoryBreakdownItem
import com.example.shmr.presentation.analytics.components.PeriodSelector
import com.example.shmr.presentation.analytics.components.TransactionItem
import com.example.shmr.presentation.common.EmptyView
import com.example.shmr.presentation.common.ErrorView
import com.example.shmr.presentation.common.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Аналитика") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (val currentState = state) {
                is AnalyticsUiState.Loading -> LoadingView()
                is AnalyticsUiState.Content -> {
                    ContentView(
                        total = currentState.total,
                        breakdown = currentState.categoryBreakdown,
                        transactions = currentState.transactions,
                        onPeriodChange = { period ->
                            // 🔥 ИСПРАВЛЕНО: используем функции геттеры
                            viewModel.loadData(period, viewModel.getCurrentType())
                        },
                        onTypeChange = { type ->
                            // 🔥 ИСПРАВЛЕНО: используем функции геттеры
                            viewModel.loadData(viewModel.getCurrentPeriod(), type)
                        }
                    )
                }
                AnalyticsUiState.Empty -> EmptyView(
                    message = "Нет данных за выбранный период"
                )
                is AnalyticsUiState.Error -> {
                    ErrorView(
                        message = currentState.message,
                        onRetry = currentState.retryAction
                    )
                }
            }
        }
    }
}

@Composable
private fun ContentView(
    total: String,
    breakdown: List<CategoryBreakdown>,
    transactions: List<Transaction>,
    onPeriodChange: (Period) -> Unit,
    onTypeChange: (TransactionType?) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Всего за период",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = total,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        item {
            PeriodSelector(
                onPeriodChange = onPeriodChange,
                onTypeChange = onTypeChange
            )
        }

        if (breakdown.isNotEmpty()) {
            item {
                Text(
                    text = "Детализация",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(
                items = breakdown,
                key = { it.category }
            ) { category ->
                CategoryBreakdownItem(category)
            }
        }

        if (transactions.isNotEmpty()) {
            item {
                Text(
                    text = "История",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
            items(
                items = transactions,
                key = { it.id }
            ) { transaction ->
                TransactionItem(transaction)
            }
        }
    }
}
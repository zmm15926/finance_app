package com.example.shmr.presentation.incomes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.presentation.common.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncomeScreen(
    viewModel: IncomeViewModel = hiltViewModel(),
    onAnalyticsClick: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state) {
        is IncomeUiState.Loading -> {
            LoadingView()
        }
        is IncomeUiState.Content -> {
            BaseScreenLayout(
                topBar = {
                    BaseTopBar(
                        periodText = "12 июня",
                        onAnalyticsClick = onAnalyticsClick,
                        onFilterClick = { /* TODO: открыть фильтры */ }
                    )
                },
                balanceLabel = "доходы, всего",
                totalAmount = currentState.totalAmount,
                items = currentState.incomes,
                itemContent = { income ->
                    BaseListItem(
                        emoji = income.emoji,
                        title = income.title,
                        trailingText = income.amountText,
                        subtitle = null,
                        onClick = { /* TODO: открыть детали */ }
                    )
                }
            )
        }
        IncomeUiState.Empty -> {
            EmptyView(message = "Нет доходов за выбранный период")
        }
        is IncomeUiState.Error -> {
            ErrorView(
                message = currentState.message,
                onRetry = currentState.retryAction
            )
        }
    }
}
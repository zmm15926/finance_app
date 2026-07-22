package com.example.shmr.presentation.expenses

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.presentation.common.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseScreen(
    viewModel: ExpenseViewModel = hiltViewModel(),
    onAnalyticsClick: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state) {
        is ExpenseUiState.Loading -> {
            LoadingView()
        }
        is ExpenseUiState.Content -> {
            BaseScreenLayout(
                topBar = {
                    BaseTopBar(
                        periodText = "12 июня",
                        onAnalyticsClick = onAnalyticsClick,
                        onFilterClick = {}
                    )
                },
                balanceLabel = "расходы, всего",
                totalAmount = currentState.totalAmount,
                items = currentState.expenses,
                itemContent = { expense ->
                    BaseListItem(
                        emoji = expense.emoji,
                        title = expense.title,
                        trailingText = expense.amountText,
                        subtitle = null,
                        onClick = { /* TODO: открыть детали */ }
                    )
                }
            )
        }
        ExpenseUiState.Empty -> {
            EmptyView(message = "Нет расходов за выбранный период")
        }
        is ExpenseUiState.Error -> {
            ErrorView(
                message = currentState.message,
                onRetry = currentState.retryAction
            )
        }
    }
}
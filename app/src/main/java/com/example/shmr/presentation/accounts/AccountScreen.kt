package com.example.shmr.presentation.accounts

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.presentation.common.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    viewModel: AccountViewModel = hiltViewModel(),
    onAnalyticsClick: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state) {
        is AccountUiState.Loading -> {
            LoadingView()
        }
        is AccountUiState.Content -> {
            BaseScreenLayout(
                topBar = {
                    BaseTopBar(
                        periodText = "12 июня",
                        onAnalyticsClick = onAnalyticsClick,
                        onFilterClick = {}
                    )
                },
                balanceLabel = "баланс, всего",
                totalAmount = currentState.totalAmount,
                items = currentState.accounts,
                itemContent = { account ->
                    BaseListItem(
                        emoji = account.emoji,
                        title = account.name,
                        trailingText = account.description,
                        subtitle = null,
                        onClick = { }
                    )
                }
            )
        }
        AccountUiState.Empty -> {
            EmptyView(message = "Нет доступных счетов")
        }
        is AccountUiState.Error -> {
            ErrorView(
                message = currentState.message,
                onRetry = currentState.retryAction
            )
        }
    }
}
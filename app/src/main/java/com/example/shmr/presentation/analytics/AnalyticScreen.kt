package com.example.shmr.presentation.analytics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shmr.presentation.analytics.components.AnalyticsContent
import com.example.shmr.presentation.analytics.components.AnalyticsTopBar
import com.example.shmr.presentation.analytics.components.bottomSheets.AnalyticsBottomSheetContent
import com.example.shmr.presentation.common.EmptyView
import com.example.shmr.presentation.common.ErrorView
import com.example.shmr.presentation.common.LoadingView

/**
 * Экран аналитики.
 *
 * Требования:
 * - Нет бизнес-логики внутри @Composable функций
 * - Используются лучшие практики Compose
 * - Все состояния отображаются корректно
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentState = state

    var currentBottomSheet by remember { mutableStateOf(AnalyticsBottomSheetType.NONE) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    Scaffold(
        topBar = {
            AnalyticsTopBar(onBackClick = onBackClick)
        },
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
                EmptyView(message = "Нет данных за выбранный период")
            }
            is AnalyticsUiState.Error -> {
                ErrorView(
                    message = currentState.message,
                    onRetry = currentState.retryAction
                )
            }
        }

        // BottomSheet для фильтров
        if (currentBottomSheet != AnalyticsBottomSheetType.NONE) {
            ModalBottomSheet(
                onDismissRequest = { currentBottomSheet = AnalyticsBottomSheetType.NONE },
                sheetState = sheetState,
                containerColor = Color.White,
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            ) {
                AnalyticsBottomSheetContent(
                    type = currentBottomSheet,
                    state = currentState as? AnalyticsUiState.Content,
                    onDone = { currentBottomSheet = AnalyticsBottomSheetType.NONE }
                )
            }
        }
    }
}
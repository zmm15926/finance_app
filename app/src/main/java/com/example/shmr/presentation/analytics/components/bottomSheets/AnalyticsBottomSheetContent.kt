package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shmr.presentation.analytics.AnalyticsBottomSheetType
import com.example.shmr.presentation.analytics.AnalyticsUiState

@Composable
fun AnalyticsBottomSheetContent(
    type: AnalyticsBottomSheetType,
    state: AnalyticsUiState.Content?,
    onDone: () -> Unit
) {
   when (type) {
                AnalyticsBottomSheetType.TYPE -> TypeBottomSheetContent(onDone = onDone)
                AnalyticsBottomSheetType.PERIOD -> PeriodBottomSheetContent(
                    onDone = onDone,
                    onApply = { start, end ->
                        // TODO: применить выбранные даты
                    }
                )

                AnalyticsBottomSheetType.CATEGORIES -> CategoriesBottomSheetContent(onApply = onDone)
                AnalyticsBottomSheetType.ACCOUNT -> AccountBottomSheetContent(onDone = onDone)
                AnalyticsBottomSheetType.DETAILS -> {
                    if (state != null) {
                        DetailsBottomSheetContent(
                            total = state.total,
                            categoryBreakdown = state.categoryBreakdown
                        )
                    }
                }

                else -> {}
            }
        }

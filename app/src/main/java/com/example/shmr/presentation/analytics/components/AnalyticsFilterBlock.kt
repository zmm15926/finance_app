package com.example.shmr.presentation.analytics.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shmr.presentation.analytics.AnalyticsBottomSheetType
import com.example.shmr.presentation.analytics.AnalyticsFiltersUiModel

@Composable
fun AnalyticsFilterBlock(
    filters: AnalyticsFiltersUiModel,
    onFilterClick: (AnalyticsBottomSheetType) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        ) {
            FilterRowItem(
                imageVector = Icons.Default.List,
                title = "Тип",
                valueText = filters.type,
                onClick = { onFilterClick(AnalyticsBottomSheetType.TYPE) }
            )
            FilterDivider()

            FilterRowItem(
                imageVector = Icons.Default.CalendarMonth,
                title = "Период",
                valueText = filters.period,
                onClick = { onFilterClick(AnalyticsBottomSheetType.PERIOD) }
            )
            FilterDivider()

            FilterRowItem(
                imageVector = Icons.Default.LocalOffer,
                title = "Статьи",
                valueText = filters.categories,
                onClick = { onFilterClick(AnalyticsBottomSheetType.CATEGORIES) }
            )
            FilterDivider()

            FilterRowItem(
                imageVector = Icons.Default.CreditCard,
                title = "Счёт",
                valueText = filters.account,
                onClick = { onFilterClick(AnalyticsBottomSheetType.ACCOUNT) }
            )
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
                tint = Color(0xFF1D1B20),
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                color = Color(0xFF1D1B20),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Normal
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
                    color = Color(0xFF1D1B20),
                    fontSize = 14.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun FilterDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        color = Color(0xFFCAC4D0).copy(alpha = 0.3f),
        thickness = 1.dp
    )
}
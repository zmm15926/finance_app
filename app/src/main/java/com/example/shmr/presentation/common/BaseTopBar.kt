package com.example.shmr.presentation.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shmr.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseTopBar(
    periodText: String = "12 июня",
    onPeriodClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {},
    onFilterClick: () -> Unit = {},
    showAnalytics: Boolean = true,
    showFilter: Boolean = true
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            TopAppBar(
                title = {
                    AssistChip(
                        onClick = onPeriodClick,
                        label = {
                            Text(
                                text = periodText,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF49454F)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                modifier = Modifier.size(20.dp),
                                imageVector = Icons.Outlined.CalendarMonth,
                                contentDescription = null,
                                tint = Color.Black
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(0xFFF3EDF7),
                            labelColor = Color.Black
                        ),
                        border = null,
                        modifier = Modifier
                            .height(32.dp)
                            .widthIn(104.dp),
                        shape = RoundedCornerShape(100.dp),
                    )
                },
                actions = {
                    if (showAnalytics) {
                        IconButton(
                            onClick = onAnalyticsClick,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_analytics),
                                modifier = Modifier.size(24.dp),
                                tint = Color(0xFF333333),
                                contentDescription = "Открыть аналитику"
                            )
                        }
                    }
                    if (showFilter) {
                        IconButton(
                            onClick = onFilterClick,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                modifier = Modifier.size(24.dp),
                                contentDescription = "Фильтры",
                                tint = Color(0xFF49454F)
                            )
                        }
                    }
                }
            )
        }
    }
}
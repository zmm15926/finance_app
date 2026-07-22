package com.example.shmr.presentation.analytics.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.models.CategoryBreakdown

@Composable
fun PieDonutChart(
    total: String,
    categoryBreakdown: List<CategoryBreakdown>,
    onDetailsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .clickable { onDetailsClick() },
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
                        style = Stroke(width = 24.dp.toPx())
                    )
                    startAngle += sweepAngle
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Всего за период",
                    fontSize = 12.sp,
                    color = Color(0xFF49454F).copy(alpha = 0.7f),
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = total,
                    fontSize = 26.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    color = Color(0xFF1D1B20)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Легенда категорий
        androidx.compose.foundation.layout.FlowRow(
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
                            .background(color = getCategoryColor(item.category), shape = CircleShape)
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

fun getCategoryColor(category: String): Color {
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
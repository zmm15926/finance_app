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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.models.CategoryBreakdown
import kotlin.math.abs

@OptIn(ExperimentalLayoutApi::class)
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
                        style = Stroke(width = 20.dp.toPx())
                    )
                    startAngle += sweepAngle
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Всего за период",
                    fontSize = 12.sp,
                    color = Color(0xFF49454F).copy(alpha = 0.6f),
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = total,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1D1B20)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            maxItemsInEachRow = 2
        ) {
            categoryBreakdown.forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .widthIn(min = 140.dp)
                        .padding(horizontal = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(color = getCategoryColor(item.category), shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.category,
                        fontSize = 13.sp,
                        color = Color(0xFF1D1B20),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

fun getCategoryColor(category: String): Color {
    return when (category) {
        "Сдача квартиры" -> Color(0xFF4CAF50)
        "Возврат налога" -> Color(0xFFFF9800)
        "Премия за проект" -> Color(0xFF8BC34A)
        "Подработка" -> Color(0xFFCDDC39)
        "Фриланс" -> Color(0xFF009688)

        "Продажа старой мебели" -> Color(0xFF9E9E9E)
        "Покупка билетов" -> Color(0xFFE91E63)
        "Магазин продуктов" -> Color(0xFF2196F3)
        "Топливо для машины" -> Color(0xFF00BCD4)
        "Покупка канцтоваров" -> Color(0xFF9C27B0)
        "Кэшбэк на карту" -> Color(0xFF3F51B5)
        "Оплата интернета" -> Color(0xFFFF5722)
        "Обед в кафе" -> Color(0xFFFFC107)
        "Подписка на сервис" -> Color(0xFF607D8B)

        "Ремонт" -> Color(0xFF9575CD)
        "Авто" -> Color(0xFF4FC3F7)
        "Другое" -> Color(0xFFFF8A65)

        else -> {
            val hash = abs(category.hashCode())
            val h = (hash % 360).toFloat()
            Color(android.graphics.Color.HSVToColor(floatArrayOf(h, 0.65f, 0.80f)))
        }
    }
}
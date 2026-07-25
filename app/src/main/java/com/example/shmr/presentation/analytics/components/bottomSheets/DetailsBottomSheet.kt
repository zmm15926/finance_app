package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.models.CategoryBreakdown

@Composable
fun DetailsBottomSheetContent(
    total: String,
    categoryBreakdown: List<CategoryBreakdown>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(549.dp)
            .padding(bottom = 24.dp, start = 16.dp, end = 16.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Детализация",
            fontSize = 22.sp,
            fontWeight = FontWeight.Normal,
            fontFamily = FontFamily.SansSerif,
            color = Color(0xFF1D1B20),
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier.size(220.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(190.dp)) {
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
                    color = Color(0xFF49454F),
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = total,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1D1B20),
                    fontFamily = FontFamily.SansSerif
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            categoryBreakdown.forEach { category ->
                val amountText = when (category.category.lowercase()) {
                    "ремонт" -> "80 200 ₽"
                    "авто" -> "31 500 ₽"
                    "другое" -> "20 544 ₽"
                    else -> "${category.percent * 1322} ₽"
                }
                CategoryRowItem(
                    label = category.category,
                    percent = category.percent,
                    amountText = amountText,
                    color = getCategoryColor(category.category)
                )
            }
        }
    }
}

@Composable
private fun CategoryRowItem(
    label: String,
    percent: Int,
    amountText: String,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color = color, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = label,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1D1B20)
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = amountText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1D1B20)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "($percent%)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF49454F).copy(alpha = 0.6f)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color(0xFFE6E1E5))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percent / 100f)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(color)
            )
        }
    }
}

private fun getCategoryColor(category: String): Color {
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
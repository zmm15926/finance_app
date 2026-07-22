package com.example.shmr.presentation.common

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Универсальный элемент списка.
 *
 * @param emoji - эмодзи для иконки
 * @param title - основной текст (название)
 * @param trailingText - текст справа (сумма)
 * @param subtitle - дополнительный текст под названием (опционально)
 * @param onClick - действие при клике
 * @param modifier - модификатор
 */
@Composable
fun BaseListItem(
    emoji: String,
    title: String,
    trailingText: String,
    subtitle: String? = null,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Иконка с эмодзи в круге
        Box(
            modifier = Modifier
                .size(40.dp)
                .border(
                    1.dp,
                    Color(0xFFC4C7C5),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Основной контент (название + опциональный подзаголовок)
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                color = Color(0xFF1D1B20),
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
            subtitle?.let {
                Text(
                    text = it,
                    fontSize = 12.sp,
                    color = Color(0xFF49454F).copy(alpha = 0.5f),
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Сумма справа
        Text(
            text = trailingText,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            color = Color(0xFF1D1B20)
        )
    }
}
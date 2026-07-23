package com.example.shmr.presentation.common

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun IconWithCircle(
    emoji: String,
    modifier: Modifier = Modifier,
    size: Int = 40,
    emojiSize: Int = 20,
    borderColor: Color = Color(0xFFC4C7C5)
) {
    Box(
        modifier = modifier
            .size(size.dp)
            .border(1.dp, borderColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = emoji,
            fontSize = emojiSize.sp
        )
    }
}
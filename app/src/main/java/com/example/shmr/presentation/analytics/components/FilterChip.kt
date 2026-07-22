package com.example.shmr.presentation.analytics.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label, fontSize = 14.sp) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (selected) Color(0xFF6750A4) else Color(0xFFEEEEEE),
            labelColor = if (selected) Color.White else Color(0xFF1D1B20)
        ),
        shape = RoundedCornerShape(20.dp),
        border = null
    )
}
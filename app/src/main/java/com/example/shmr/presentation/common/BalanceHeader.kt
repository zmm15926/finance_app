package com.example.shmr.presentation.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun BalanceHeader(
    label: String,
    amount: String,
    modifier: Modifier = Modifier,
    labelColor: Color = Color(0xFF49454F).copy(alpha = 0.5f),
    amountColor: Color = Color(0xFF1D1B20)
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(117.dp)
            .padding(top = 12.dp, start = 20.dp, end = 20.dp, bottom = 32.dp)
    ) {
        Text(
            text = label,
            color = labelColor,
            fontSize = 14.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = amount,
            color = amountColor,
            style = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 45.sp,
                lineHeight = 45.sp,
                letterSpacing = (-0.01).em,
                lineHeightStyle = LineHeightStyle(
                    alignment = LineHeightStyle.Alignment.Center,
                    trim = LineHeightStyle.Trim.None
                )
            )
        )
    }
}
package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AccountBottomSheetContent() {
    Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
        Text("Счёт", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Выбор счёта (заглушка)", color = Color.Gray)
    }
}
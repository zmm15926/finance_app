package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TypeBottomSheetContent(onDone: () -> Unit) {
    var selectedType by remember { mutableStateOf("Расходы") }

    Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
        Text("Тип", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
        Spacer(modifier = Modifier.height(16.dp))

        listOf("Расходы", "Доходы", "Всё").forEach { type ->
            Row(
                modifier = Modifier.fillMaxWidth().height(48.dp).clickable { selectedType = type },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(type, fontSize = 16.sp)
                RadioButton(
                    selected = (selectedType == type),
                    onClick = { selectedType = type },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF6750A4))
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onDone,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            shape = RoundedCornerShape(100.dp)
        ) {
            Text("ГОТОВО", color = Color.White, fontWeight = FontWeight.Medium)
        }
    }
}
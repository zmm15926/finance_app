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
fun CategoriesBottomSheetContent(onApply: () -> Unit) {
    val items = listOf("Ремонт", "Авто", "Другое", "Продукты", "Транспорт")
    val selectedItems = remember { mutableStateListOf("Ремонт", "Авто") }

    Column(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
        Text("Статьи", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1D1B20))
        Spacer(modifier = Modifier.height(16.dp))

        items.forEach { category ->
            Row(
                modifier = Modifier.fillMaxWidth().height(48.dp).clickable {
                    if (selectedItems.contains(category)) selectedItems.remove(category) else selectedItems.add(category)
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(category, fontSize = 16.sp)
                Checkbox(
                    checked = selectedItems.contains(category),
                    onCheckedChange = { checked ->
                        if (checked) selectedItems.add(category) else selectedItems.remove(category)
                    },
                    colors = CheckboxDefaults.colors(checkedColor = Color(0xFF6750A4))
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onApply,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6750A4)),
            shape = RoundedCornerShape(100.dp)
        ) {
            Text("Применить", color = Color.White, fontWeight = FontWeight.Medium)
        }
    }
}
package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AccountBottomSheetContent(
    onDone: () -> Unit = {}
) {
    var selectedAccount by remember { mutableStateOf("Все счета") }

    val accounts = listOf(
        "Все счета",
        "Сбербанк",
        "Тинькофф",
        "Наличные"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = "Счёт",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1D1B20)
        )

        Spacer(modifier = Modifier.height(16.dp))

        accounts.forEach { account ->
            AccountRowItem(
                account = account,
                isSelected = selectedAccount == account,
                onClick = { selectedAccount = account }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6750A4)
            ),
            shape = RoundedCornerShape(100.dp)
        ) {
            Text(
                text = "ГОТОВО",
                color = Color.White,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun AccountRowItem(
    account: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { onClick() }
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(getAccountColor(account)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = getAccountInitial(account),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Column {
                Text(
                    text = account,
                    fontSize = 16.sp,
                    color = Color(0xFF1D1B20),
                    fontWeight = FontWeight.Medium
                )
                if (account == "Сбербанк") {
                    Text(
                        text = "Дебетовая карта",
                        fontSize = 12.sp,
                        color = Color(0xFF757575)
                    )
                }
            }
        }

        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color(0xFF6750A4)
            )
        )
    }
}

private fun getAccountColor(account: String): Color {
    return when (account) {
        "Все счета" -> Color(0xFF9E9E9E)
        "Сбербанк" -> Color(0xFF4CAF50)
        "Тинькофф" -> Color(0xFFFF9800)
        "Наличные" -> Color(0xFF2196F3)
        else -> Color(0xFF9E9E9E)
    }
}

private fun getAccountInitial(account: String): String {
    return when (account) {
        "Все счета" -> "В"
        "Сбербанк" -> "С"
        "Тинькофф" -> "Т"
        "Наличные" -> "Н"
        else -> account.take(1)
    }
}
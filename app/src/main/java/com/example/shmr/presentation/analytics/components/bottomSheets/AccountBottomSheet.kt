package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import com.example.shmr.domain.models.AccountUiModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountsBottomSheet(
    selectedAccountId: String?,
    accounts: List<AccountUiModel>,
    onAccountSelected: (AccountUiModel) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp), // Твои 24px из Figma
        containerColor = MaterialTheme.colorScheme.surface,
        dragHandle = { BottomSheetDefaults.DragHandle() }, // Полоска сверху шторки
        modifier = modifier
            .width(412.dp) // Ширина из Figma (на реальных устройствах лучше fillMaxWidth)
            .heightIn(max = 480.dp) // Ограничение по высоте из Figma
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding() // Отступ под системную навигацию Android
                .padding(horizontal = 16.dp)
        ) {
            // Заголовок шторки
            Text(
                text = "Счёт",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            // Список счетов
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // Пункт "Все счета"
                item {
                    AccountRow(
                        title = "Все счета",
                        description = null,
                        emoji = "🌐",
                        isSelected = selectedAccountId == null,
                        onClick = {
                            onAccountSelected(AccountUiModel(
                                id = "all", name = "Все счета", description = null,
                            ))
                        }
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                }

                // Динамический список из сети/БД
                items(accounts) { account ->
                    AccountRow(
                        title = account.name,
                        description = account.description,
                        isSelected = account.id == selectedAccountId,
                        onClick = { onAccountSelected(account) }
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                }
            }
        }
    }
}

@Composable
private fun AccountRow(
    title: String,
    description: String?,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            // Плейсхолдер для иконки (как на макете)
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .padding(end = 12.dp)
                // Тут можно добавить фон/иконку банка
            )

            Column {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                if (!description.isNullSizeOrEmpty()) {
                    Text(
                        text = description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Галочка выбранного элемента
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Выбрано",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// Вспомогательная функция для проверки строк
private fun String?.isNullSizeOrEmpty(): Boolean = this == null || this.isEmpty()

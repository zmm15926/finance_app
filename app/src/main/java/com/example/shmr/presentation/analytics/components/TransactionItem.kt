package com.example.shmr.presentation.analytics.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shmr.domain.models.Transaction
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.ui.platform.LocalLocale
import com.example.shmr.domain.models.TransactionType

/**
 * Отрисовывает одну транзакцию в истории.
 *
 * @param transaction - доменная модель транзакции
 *
 * ПОЧЕМУ ПРОСТОЙ Row?
 * - Транзакция отображается в строку: категория | дата | сумма
 * - Цвет суммы зависит от типа (красный для расходов, зелёный/синий для доходов).
 */
@Composable
fun TransactionItem(transaction: Transaction) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        // Категория
        Text(
            text = transaction.category,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge
        )

        // Дата в формате "день.месяц"
        // ПОЧЕМУ SimpleDateFormat?
        // - Преобразует Date в строку нужного формата.
        // - "dd.MM" - день и месяц с ведущими нулями.
        Text(
            text = SimpleDateFormat("dd.MM", LocalLocale.current.platformLocale).format(transaction.date),
            modifier = Modifier.padding(end = 8.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Сумма (цвет зависит от типа)
        Text(
            text = "${transaction.amount.toInt()} ₽",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = when (transaction.type) {
                TransactionType.EXPENSE -> MaterialTheme.colorScheme.error  // красный
                TransactionType.INCOME -> MaterialTheme.colorScheme.primary  // синий/зелёный
            }
        )
    }
}
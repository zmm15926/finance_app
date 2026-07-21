// package com.example.shmr.presentation.analytics.components
//
// import androidx.compose.foundation.layout.Column
// import androidx.compose.foundation.layout.Row
// import androidx.compose.foundation.layout.fillMaxWidth
// import androidx.compose.material3.AssistChip
// import androidx.compose.material3.AssistChipDefaults
// import androidx.compose.material3.MaterialTheme
// import androidx.compose.material3.Text
// import androidx.compose.runtime.Composable
// import androidx.compose.runtime.getValue
// import androidx.compose.runtime.mutableStateOf
// import androidx.compose.runtime.remember
// import androidx.compose.runtime.setValue
// import androidx.compose.ui.Modifier
// import androidx.compose.ui.unit.dp
// import com.example.shmr.domain.models.TransactionType
// import com.example.shmr.presentation.analytics.Period
//
// @Composable
// fun PeriodSelector(
//     onPeriodChange: (Period) -> Unit,
//     onTypeChange: (TransactionType?) -> Unit
// ) {
//     var selectedPeriod by remember { mutableStateOf(Period.THIS_MONTH) }
//     var selectedType by remember { mutableStateOf<TransactionType?>(null) }
//
//     Column(
//         verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
//     ) {
//         Row(
//             modifier = Modifier.fillMaxWidth(),
//             horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
//         ) {
//             Period.values().forEach { period ->
//                 AssistChip(
//                     onClick = {
//                         selectedPeriod = period
//                         onPeriodChange(period)
//                     },
//                     label = { Text(periodLabel(period)) },
//                     colors = AssistChipDefaults.assistChipColors(
//                         containerColor = if (selectedPeriod == period)
//                             MaterialTheme.colorScheme.primaryContainer
//                         else
//                             MaterialTheme.colorScheme.surfaceVariant
//                     ),
//                     modifier = Modifier.weight(1f)
//                 )
//             }
//         }
//
//         Row(
//             modifier = Modifier.fillMaxWidth(),
//             horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
//         ) {
//             listOf(null, TransactionType.EXPENSE, TransactionType.INCOME).forEach { type ->
//                 AssistChip(
//                     onClick = {
//                         selectedType = type
//                         onTypeChange(type)
//                     },
//                     label = { Text(typeLabel(type)) },
//                     colors = AssistChipDefaults.assistChipColors(
//                         containerColor = if (selectedType == type)
//                             MaterialTheme.colorScheme.primaryContainer
//                         else
//                             MaterialTheme.colorScheme.surfaceVariant
//                     ),
//                     modifier = Modifier.weight(1f)
//                 )
//             }
//         }
//     }
// }
//
// private fun periodLabel(period: Period): String = when (period) {
//     Period.THIS_MONTH -> "Этот месяц"
//     Period.LAST_MONTH -> "Прошлый месяц"
//     Period.CUSTOM -> "Произвольно"
// }
//
// private fun typeLabel(type: TransactionType?): String = when (type) {
//     null -> "Все"
//     TransactionType.EXPENSE -> "Расходы"
//     TransactionType.INCOME -> "Доходы"
// }
package com.example.shmr.presentation.analytics.components.bottomSheets

import androidx.compose.foundation.background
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
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*

@Composable
fun PeriodBottomSheetContent(
    onDone: () -> Unit = {},
    onApply: (startDate: String, endDate: String) -> Unit = { _, _ -> }
) {
    var selectedPeriod by remember { mutableStateOf("За месяц") }
    var customStartDate by remember { mutableStateOf("20.01.2026") }
    var customEndDate by remember { mutableStateOf("05.02.2026") }
    var showCalendar by remember { mutableStateOf(false) }
    var currentMonth by remember { mutableStateOf(LocalDate.now().withDayOfMonth(1)) }
    var selectedStartDate by remember { mutableStateOf<LocalDate?>(null) }
    var selectedEndDate by remember { mutableStateOf<LocalDate?>(null) }

    val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    val monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale("ru"))
    val periods = listOf("За неделю", "За месяц", "За квартал", "За год")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = "Период",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1D1B20)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showCalendar = !showCalendar },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF5F5F5)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Произвольный",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF1D1B20)
                    )
                    RadioButton(
                        selected = selectedPeriod == "Произвольный",
                        onClick = {
                            selectedPeriod = "Произвольный"
                            showCalendar = true
                        },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color(0xFF6750A4)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White
                    ) {
                        Text(
                            text = customStartDate,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            fontSize = 14.sp,
                            color = Color(0xFF1D1B20)
                        )
                    }
                    Text(
                        text = "—",
                        fontSize = 14.sp,
                        color = Color(0xFF757575),
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White
                    ) {
                        Text(
                            text = customEndDate,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            fontSize = 14.sp,
                            color = Color(0xFF1D1B20)
                        )
                    }
                }
            }
        }

        if (showCalendar) {
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Произвольный период",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1D1B20)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (selectedStartDate != null && selectedEndDate != null) {
                            formatDateRange(selectedStartDate!!, selectedEndDate!!)
                        } else if (selectedStartDate != null) {
                            "${selectedStartDate!!.dayOfMonth} ${selectedStartDate!!.month.getDisplayName(TextStyle.SHORT, Locale("ru"))} — ..."
                        } else {
                            "Выберите даты"
                        },
                        fontSize = 14.sp,
                        color = Color(0xFF6750A4)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { currentMonth = currentMonth.minusMonths(1) }
                        ) {
                            Text("<", fontSize = 20.sp, color = Color(0xFF1D1B20))
                        }

                        Text(
                            text = currentMonth.format(monthFormatter).replaceFirstChar { it.uppercase() },
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1D1B20)
                        )

                        IconButton(
                            onClick = { currentMonth = currentMonth.plusMonths(1) }
                        ) {
                            Text(">", fontSize = 20.sp, color = Color(0xFF1D1B20))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    CalendarGrid(
                        currentMonth = currentMonth,
                        selectedStartDate = selectedStartDate,
                        selectedEndDate = selectedEndDate,
                        onDateSelected = { date ->
                            if (selectedStartDate == null || (selectedStartDate != null && selectedEndDate != null)) {
                                selectedStartDate = date
                                selectedEndDate = null
                                customStartDate = date.format(dateFormatter)
                            } else if (selectedEndDate == null) {
                                if (date.isBefore(selectedStartDate)) {
                                    selectedEndDate = selectedStartDate
                                    selectedStartDate = date
                                    customEndDate = selectedEndDate?.format(dateFormatter) ?: ""
                                    customStartDate = date.format(dateFormatter)
                                } else {
                                    selectedEndDate = date
                                    customEndDate = date.format(dateFormatter)
                                }
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                selectedStartDate = null
                                selectedEndDate = null
                                customStartDate = "20.01.2026"
                                customEndDate = "05.02.2026"
                                showCalendar = false
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color(0xFF1D1B20)
                            )
                        ) {
                            Text("Отмена", fontSize = 14.sp)
                        }

                        Button(
                            onClick = {
                                if (selectedStartDate != null && selectedEndDate != null) {
                                    customStartDate = selectedStartDate!!.format(dateFormatter)
                                    customEndDate = selectedEndDate!!.format(dateFormatter)
                                    onApply(customStartDate, customEndDate)
                                }
                                showCalendar = false
                                onDone()
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF6750A4)
                            )
                        ) {
                            Text("Применить", fontSize = 14.sp, color = Color.White)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Быстрый выбор",
            fontSize = 14.sp,
            color = Color(0xFF757575),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        periods.forEach { period ->
            PeriodRowItem(
                period = period,
                isSelected = selectedPeriod == period,
                onClick = {
                    selectedPeriod = period
                    showCalendar = false
                    val now = LocalDate.now()
                    when (period) {
                        "За неделю" -> {
                            customStartDate = now.minusWeeks(1).format(dateFormatter)
                            customEndDate = now.format(dateFormatter)
                        }
                        "За месяц" -> {
                            customStartDate = now.minusMonths(1).format(dateFormatter)
                            customEndDate = now.format(dateFormatter)
                        }
                        "За квартал" -> {
                            customStartDate = now.minusMonths(3).format(dateFormatter)
                            customEndDate = now.format(dateFormatter)
                        }
                        "За год" -> {
                            customStartDate = now.minusYears(1).format(dateFormatter)
                            customEndDate = now.format(dateFormatter)
                        }
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                selectedPeriod = "Произвольный"
                onDone()
            },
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
private fun CalendarGrid(
currentMonth: LocalDate,
selectedStartDate: LocalDate?,
selectedEndDate: LocalDate?,
onDateSelected: (LocalDate) -> Unit
) {
    val daysInMonth = currentMonth.lengthOfMonth()
    val firstDayOfMonth = currentMonth.withDayOfMonth(1)
    val firstDayOfWeek = firstDayOfMonth.dayOfWeek.value
    val weekDays = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            weekDays.forEach { day ->
                Text(
                    text = day,
                    fontSize = 12.sp,
                    color = Color(0xFF757575),
                    modifier = Modifier.weight(1f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        var day = 1
        var row = 0
        while (row < 6 && day <= daysInMonth) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (col in 0..6) {
                    val dayOfWeek = col + 1
                    val isInMonth = (row > 0 || dayOfWeek >= firstDayOfWeek) && day <= daysInMonth

                    if (isInMonth) {
                        val currentDate = currentMonth.withDayOfMonth(day)
                        val isSelected = currentDate == selectedStartDate || currentDate == selectedEndDate
                        val isInRange = if (selectedStartDate != null && selectedEndDate != null) {
                            currentDate.isAfter(selectedStartDate) && currentDate.isBefore(selectedEndDate)
                        } else false

                        CalendarDayCell(
                            day = day,
                            isSelected = isSelected,
                            isInRange = isInRange,
                            onClick = { onDateSelected(currentDate) }
                        )
                        day++
                    } else {
                        Spacer(modifier = Modifier.weight(1f).height(32.dp))
                    }
                }
            }
            row++
        }
    }
}

@Composable
private fun CalendarDayCell(
    day: Int,
    isSelected: Boolean,
    isInRange: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(32.dp)
            .clickable { onClick() }
            .background(
                color = when {
                    isSelected -> Color(0xFF6750A4)
                    isInRange -> Color(0xFFE8DEF8)
                    else -> Color.Transparent
                },
                shape = RoundedCornerShape(4.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.toString(),
            fontSize = 14.sp,
            color = if (isSelected) Color.White else Color(0xFF1D1B20),
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun PeriodRowItem(
    period: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable { onClick() }
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = period,
            fontSize = 16.sp,
            color = Color(0xFF1D1B20),
            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
        )

        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color(0xFF6750A4)
            )
        )
    }
}

private fun formatDateRange(start: LocalDate, end: LocalDate): String {
    return "${start.dayOfMonth} ${start.month.getDisplayName(TextStyle.SHORT, Locale("ru"))} ${start.year} — ${end.dayOfMonth} ${end.month.getDisplayName(TextStyle.SHORT, Locale("ru"))} ${end.year}"
}
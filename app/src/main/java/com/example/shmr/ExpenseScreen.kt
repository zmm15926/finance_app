package com.example.shmr

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.ExpenseUiModel
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseScreen(title: String, totalAmount: String, items: List<ExpenseUiModel>) {
    Scaffold(
        containerColor = Color(0xFFFEF7FF),
        topBar = {
            Surface(
                //modifier = Modifier.fillMaxWidth(),
                //color = Color(0xFFFEF7FF)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    TopAppBar(
                        title = {
                            AssistChip(
                                onClick = { /* ... */ },
                                label = {
                                    Text(
                                        text = "12 июня",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.size(width = 56.dp, height = 20.dp),
                                        color = Color(0xFF49454F)
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        modifier = Modifier.size(20.dp),
                                        imageVector = Icons.Outlined.CalendarMonth,
                                        contentDescription = null,
                                        tint = Color.Black
                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = Color(0xFFF3EDF7)
                                ),
                                border = null,
                                modifier = Modifier
                                    .height(32.dp)
                                    .widthIn(104.dp),
                                shape = RoundedCornerShape(100.dp),
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = { },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_analytics),
                                    modifier = Modifier.size(24.dp),
                                    tint = Color(0xFF333333),
                                    contentDescription = "Открыть аналитику"
                                )
                            }
                            IconButton(
                                onClick = {},
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Tune,
                                    modifier = Modifier.size(24.dp),
                                    contentDescription = "Фильтры аналитики",
                                    tint = Color(0xFF49454F)
                                )

                            }
                        })
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(117.dp)
                            .padding(
                                top = 12.dp,
                                start = 20.dp,
                                end = 20.dp,
                                bottom = 32.dp
                            )


                    ) {
                        Text(
                            text = "расходы, всего",
                            color = Color(0xFF49454F).copy(alpha = 0.5f),
                            fontSize = 14.sp,
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                        )
                        Text(
                            text = totalAmount,
                            color = Color(0xFF1D1B20),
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
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding(),
                bottom = 120.dp
            )
        ) {
            items(items) { item ->
                BaseListItem(

                    leading = {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .border(1.dp, Color(0xFFC4C7C5), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = item.icon),
                                contentDescription = null,
                                tint = Color.Unspecified,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(2.dp))
                    },
                    content = {
                        Text(
                            text = item.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1D1B20),
                            fontFamily = FontFamily.SansSerif,
                        )
                    },
                    trailing = {
                        Text(
                            text = item.amountText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1D1B20),
                            fontFamily = FontFamily.SansSerif
                        )
                    }
                )

            }
        }

    }


}
@Composable
fun BaseListItem(
    leading: @Composable () -> Unit,
    content: @Composable () -> Unit,
    trailing: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leading()
        Spacer(modifier = Modifier.width(16.dp))
        Box(modifier = Modifier.weight(1f)) {
            content()
        }
        Spacer(modifier = Modifier.width(16.dp))
        trailing()
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreen() {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize()) {
        //CostsScreen(onFabClick = { showBottomSheet = true })
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState,
                containerColor = Color.White,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                scrimColor = Color.Black.copy(alpha = 0.32f)
            ) {
                BottomSheetContent(onDismiss = { showBottomSheet = false })
            }
        }
    }
}

@Composable
fun BottomSheetContent(onDismiss: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "214 ₽",
            fontSize = 45.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(vertical = 24.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            ParameterRow(label = "Статья", value = "Ремонт")
            ParameterRow(label = "Дата", value = "20 февраля")
            ParameterRow(label = "Время", value = "23:42")
            ParameterRow(label = "Счёт", value = "Я")
        }
    }
}

@Composable
fun ParameterRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.Gray, fontSize = 16.sp)
        Box(
            modifier = Modifier
                .background(Color(0.1f, 0.1f, 0.1f, 0.05f), RoundedCornerShape(20.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(text = value, fontWeight = FontWeight.Medium)
        }
    }
}



package com.example.shmr

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.shmr.domain.AccountUiModel
import com.example.shmr.domain.MockData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    totalAmount: String, items: List<AccountUiModel>
    //OnAnalyticScreen:()->Unit
) {
    Scaffold(
        containerColor = Color(0xFFFEF7FF),
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    TopAppBar(
                        title = {
                            AssistChip(
                                onClick = { /* ... */ },
                                label = { Text(text = "12 июня",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.size(width = 56.dp, height = 20.dp),
                                    color = Color(0xFF49454F))
                                },
                                leadingIcon = { Icon(
                                    modifier = Modifier.size(20.dp),
                                    imageVector = Icons.Outlined.CalendarMonth,
                                    contentDescription = null,
                                    tint = Color.Black
                                ) },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = Color(0xFFF3EDF7),
                                    labelColor = Color.Black
                                ),
                                border = null,
                                modifier = Modifier
                                    .height(32.dp)
                                    .widthIn(104.dp),
                                shape = RoundedCornerShape(100.dp),
                            )
                        },
                        actions = {
                            IconButton(onClick = {  },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_analytics),
                                    modifier = Modifier.size(24.dp),
                                    tint = Color(0xFF333333),
                                    contentDescription = "Открыть аналитику"
                                )
                            }
                            IconButton(onClick = {},
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Tune,
                                    modifier = Modifier.size(24.dp),
                                    contentDescription = "Фильтры аналитики",
                                    tint = Color(0xFF49454F)
                                )

                            }
                        }
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(117.dp)
                            .padding(top = 12.dp, start = 20.dp, end = 20.dp, bottom = 32.dp)


                    ) {
                        Text(
                            text = "баланс, всего",
                            color = Color(0xFF49454F).copy(alpha = 0.5f),
                            fontSize = 14.sp,
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text =totalAmount,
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
    ) {innerPadding ->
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
                            text = item.name,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF1D1B20),
                            fontFamily = FontFamily.SansSerif,
                        )
                    },
                    trailing = {
                        Text(
                            text = item.balance,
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


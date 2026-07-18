package com.example.shmr

import android.R.attr.category
import android.graphics.drawable.Icon
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Аналитика", color = Color(0xFF1D1B20), fontSize = 28.sp) },
                navigationIcon = {
                    IconButton(onClick = {  }){
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад",
                            tint = Color.Black

                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding
        ) {
            item {
                Box(modifier = Modifier.clickable {  }) {
                    PieDonut(totalAmount = "123")
                }
            }
            item{
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = " bhgfdxf", fontSize = 14.sp, color = Color.Black)
                }
            }
        }
    }
}

@Composable
fun PieDonut(totalAmount: String){
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(16.dp)
    ) {
        Canvas(modifier = Modifier.size(140.dp)) {
            drawArc(color = Color(0xFFBB86FC), startAngle = -90f, sweepAngle = 220f, useCenter = false, style = Stroke(18.dp.toPx()))
            drawArc(color = Color(0xFF03DAC6), startAngle = 130f, sweepAngle = 86f, useCenter = false, style = Stroke(18.dp.toPx()))
            drawArc(color = Color(0xFFCF6679), startAngle = 216f, sweepAngle = 54f, useCenter = false, style = Stroke(18.dp.toPx()))
        }
        Column(horizontalAlignment = Alignment.CenterVertically as Alignment.Horizontal) {
            Text("Всего за период", fontSize = 11.sp, color = Color.Gray)
            Text(totalAmount, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}




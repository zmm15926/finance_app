package com.example.shmr.presentation.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shmr.domain.models.AccountUiModel
import com.example.shmr.domain.models.ExpenseUiModel
import com.example.shmr.domain.models.IncomeUiModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T : Any> BaseScreenLayout(
    containerColor: Color = Color(0xFFFEF7FF),
    topBar: @Composable () -> Unit,
    balanceLabel: String,
    totalAmount: String,
    items: List<T>,
    modifier: Modifier = Modifier,
    itemContent: @Composable (T) -> Unit,
    onItemClick: ((T) -> Unit)? = null
) {
    Scaffold(
        containerColor = containerColor,
        topBar = topBar
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            BalanceHeader(
                label = balanceLabel,
                amount = totalAmount
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 120.dp)
            ) {
                items(
                    items = items,
                    key = {
                        when (it) {
                            is ExpenseUiModel -> it.id
                            is IncomeUiModel -> it.id
                            is AccountUiModel -> it.id
                            else -> it.hashCode()
                        }
                    }
                ) { item ->
                    itemContent(item)
                }
            }
        }
    }
}
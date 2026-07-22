package com.example.shmr.presentation.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Отображение состояния загрузки.
 *
 * ПОЧЕМУ BOX С CENTER?
 * - Центрируем индикатор загрузки по центру экрана.
 * - fillMaxSize() занимает всё доступное пространство.
 */
@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
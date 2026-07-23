package com.example.shmr.presentation.accounts

import com.example.shmr.domain.models.AccountUiModel

sealed class AccountUiState {

    object Loading : AccountUiState()

    data class Content(
        val totalAmount: String,
        val accounts: List<AccountUiModel>
    ) : AccountUiState()

    object Empty : AccountUiState()

    data class Error(
        val message: String,
        val retryAction: () -> Unit
    ) : AccountUiState()
}
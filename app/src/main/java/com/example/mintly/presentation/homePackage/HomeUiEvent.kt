package com.example.mintly.presentation.homePackage

import com.example.mintly.room.Transaction
import com.example.mintly.room.TransactionCategory

sealed class HomeUiEvent {

    data class OnDeleteTransaction(
        val transaction: Transaction
    ) : HomeUiEvent()





}
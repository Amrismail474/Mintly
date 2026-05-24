package com.example.mintly.presentation.AddScreen

import com.example.mintly.room.TransactionAccount
import com.example.mintly.room.TransactionCategory
import java.time.LocalDate

data class AddPageUiState(
    val date:String = LocalDate.now().toString(),
    val amount:String = "",
    val category: TransactionCategory = TransactionCategory.Other,
    val account: TransactionAccount = TransactionAccount.Add,
    val note:String = "",
    val isIncome:Boolean = false
)
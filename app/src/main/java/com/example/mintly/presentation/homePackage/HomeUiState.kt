package com.example.mintly.presentation.homePackage

import com.example.mintly.room.Transaction
import com.example.mintly.room.TransactionCategory
import com.example.mintly.room.TransactionEntity

data class HomeUiState (
    val date:String="",
    val amount:Double =0.0,
    val category: TransactionCategory = TransactionCategory.Other,
    val transactions: List<Transaction> = emptyList(),
    val totalIncome: Double = 0.0,
    val totalExpenses: Double = 0.0,
    val balance: Double = 0.0,
    val isLoading: Boolean = false,

)


package com.example.mintly.room

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "transaction")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val date:String="",
    val amount:Double =0.0,
    val category: TransactionCategory= TransactionCategory.Other,
    val title: String = "",
    val isIncome: Boolean = false
)
data class Transaction(
    val id: Int,
    val date:String="",
    val amount:Double =0.0,
    val category: TransactionCategory= TransactionCategory.Other,
    val isIncome: Boolean = false
)

fun TransactionEntity.toTransaction()=Transaction(
    id = id,
    date=date,
    amount = amount,
    category = category,
    isIncome = isIncome
)

fun Transaction.toTransactionEntity()=TransactionEntity(
    id = id,
    date=date,
    amount = amount,
    category = category,
    isIncome = isIncome
)


enum class TransactionCategory {
    Food,
    Transport,
    Data,
    Airtime,
    Housing,
    Entertainment,
    Salary,
    Other
}

enum class TransactionAccount {
   Cash, BankAccounts, Card, Add
}
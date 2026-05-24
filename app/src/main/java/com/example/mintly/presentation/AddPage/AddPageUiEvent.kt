package com.example.mintly.presentation.AddPage

import com.example.mintly.presentation.homePackage.HomeUiEvent
import com.example.mintly.room.TransactionAccount
import com.example.mintly.room.TransactionCategory

sealed class AddPageUiEvent {
    data class OnDateChanged(val date:String):AddPageUiEvent()
    data class OnAmountChanged(val amount:String):AddPageUiEvent()
    data class OnCategoryChanged(val category: TransactionCategory):AddPageUiEvent()
    data class OnAccountChanged(val account: TransactionAccount):AddPageUiEvent()
    data class OnNoteChanged(val note:String):AddPageUiEvent()
    data class OnIsIncomeChanged(val income:Boolean):AddPageUiEvent()
    data object OnSaveTransaction:AddPageUiEvent()
    data object IsIncome: AddPageUiEvent()

}
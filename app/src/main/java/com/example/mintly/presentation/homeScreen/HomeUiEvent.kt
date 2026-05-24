package com.example.mintly.presentation.homeScreen

import com.example.mintly.room.Transaction

sealed class HomeUiEvent {

    data class OnDeleteTransaction(
        val transaction: Transaction
    ) : HomeUiEvent()





}
package com.example.mintly.presentation.homeScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mintly.repo.TransactionRepo
import com.example.mintly.room.toTransaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: TransactionRepo
): ViewModel(){


    private val _homeUiState = MutableStateFlow(HomeUiState())
    val homeUiState = _homeUiState.asStateFlow()


    init {
        viewModelScope.launch {
            repo.getAllDbTransaction().collect { entityList ->
                val transactions = entityList.map { it.toTransaction() }
                _homeUiState.update {
                    it.copy(
                        transactions = transactions,
                        totalIncome = transactions
                            .filter { it.isIncome }
                            .sumOf { it.amount },
                        totalExpenses = transactions
                            .filter { !it.isIncome }
                            .sumOf { it.amount },
                        balance = transactions
                            .filter { it.isIncome }
                            .sumOf { it.amount } -
                                transactions
                                    .filter { !it.isIncome }
                                    .sumOf { it.amount }
                    )
                }
            }
        }
    }



    fun onEvent(event: HomeUiEvent) {
        when (event) {
            is HomeUiEvent.OnDeleteTransaction -> {
                viewModelScope.launch {
                    repo.deleteTransaction ( event.transaction.id)
                }
            }


        }
    }


}
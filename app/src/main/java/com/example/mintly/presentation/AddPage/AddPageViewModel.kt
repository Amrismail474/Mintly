package com.example.mintly.presentation.AddPage

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mintly.repo.TransactionRepo
import com.example.mintly.room.TransactionEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalTime
import javax.inject.Inject

@HiltViewModel
class AddPageViewModel @Inject constructor(
    private val repository: TransactionRepo
) : ViewModel() {

    private val _state = MutableStateFlow(AddPageUiState())
    val state = _state.asStateFlow()

    fun onEvent(event: AddPageUiEvent) {
        when (event) {
            is AddPageUiEvent.OnDateChanged -> {
                _state.update { it.copy(date = event.date) }
            }
            is AddPageUiEvent.OnAmountChanged -> {
                _state.update { it.copy(amount = event.amount) }
            }
            is AddPageUiEvent.OnCategoryChanged -> {
                _state.update { it.copy(category = event.category) }
            }
            is AddPageUiEvent.OnAccountChanged -> {
                _state.update { it.copy(account = event.account) }
            }
            is AddPageUiEvent.OnNoteChanged -> {
                _state.update { it.copy(note = event.note) }
            }
            is AddPageUiEvent.OnIsIncomeChanged -> {
                _state.update { it.copy(isIncome = event.income) }
            }
            AddPageUiEvent.OnSaveTransaction -> {
                saveTransaction()
            }

            AddPageUiEvent.IsIncome -> {_state.update { it.copy(isIncome = !_state.value.isIncome) }}
        }
    }

    private fun saveTransaction() {
        val state = _state.value
        Log.d("SaveTransaction", "isIncome: ${state.isIncome}")
        Log.d("SaveTransaction", "amount: ${state.amount}")
        Log.d("SaveTransaction", "category: ${state.category}")
        if (state.amount.isEmpty()) return

        viewModelScope.launch {
            repository.insertTransaction(
                TransactionEntity(
                    title = state.note.ifEmpty { state.category.name },
                    amount = state.amount.toDoubleOrNull() ?: 0.0,
                    category = state.category,
                    date = state.date,
                    isIncome = state.isIncome
                )
            )
        }
    }
}
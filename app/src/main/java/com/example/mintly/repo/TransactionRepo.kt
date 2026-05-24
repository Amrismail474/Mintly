package com.example.mintly.repo

import com.example.mintly.room.TransactionDao
import com.example.mintly.room.TransactionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TransactionRepo @Inject constructor(private val dao: TransactionDao) {

    suspend fun getAllDbTransaction(): Flow<List<TransactionEntity>> {
        return dao.getAllTransaction()
    }
    suspend fun insertTransaction(transactionEntity: TransactionEntity){
        dao.insert(transactionEntity)
    }

    suspend fun deleteAllTransactions(){
        dao.clearAllTransaction()
    }

    suspend fun deleteTransaction(id:Int){
        dao.clearTransaction(id)
    }
}
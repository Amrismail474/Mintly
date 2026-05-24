package com.example.mintly.room

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface TransactionDao {
    @Query("SELECT * FROM `transaction`")
    fun getAllTransaction(): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(transactions: List<TransactionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transactions: TransactionEntity)

    @Query("DELETE FROM `transaction`")
    suspend fun clearAllTransaction()

    @Query("DELETE FROM `transaction` WHERE id=:id")
    suspend fun clearTransaction(id:Int)



}
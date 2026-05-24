package com.example.mintly.room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TransactionEntity::class], version = 2, exportSchema = true,)
abstract class MintyDatabase : RoomDatabase() {
    abstract fun TransactionDao(): TransactionDao
}
package com.example.mintly

import android.content.Context
import androidx.room.Room
import com.example.mintly.repo.TransactionRepo
import com.example.mintly.room.MintyDatabase
import com.example.mintly.room.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MintyDatabase {
        return Room.databaseBuilder(
            context,
            MintyDatabase::class.java,
            "payHajjDatabase"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideTransactionDao(mintyDatabase:MintyDatabase):TransactionDao =  mintyDatabase.TransactionDao()

    @Provides
    @Singleton
    fun provideTransactionRepo(dao: TransactionDao):TransactionRepo{
        return TransactionRepo(dao)
    }

}
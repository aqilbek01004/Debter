package com.example.myapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DebtDao {
    @Query("SELECT * FROM Debts")
    fun getAllDebts(): Flow<List<DebtModel>>

    @Insert
    suspend fun addDebt(debt: DebtModel)
}
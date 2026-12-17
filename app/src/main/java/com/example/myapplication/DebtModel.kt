package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Debts")
data class DebtModel (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val owesMe: Boolean,
    val amount: Double,
    val note: String? = null,
    val date: String,
)

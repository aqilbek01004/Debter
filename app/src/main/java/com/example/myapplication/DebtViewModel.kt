package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class DebtViewModel(private val dao: DebtDao) : ViewModel() {

    val debtList: StateFlow<List<DebtModel>> = dao.getAllDebts().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun addDebt(debt: DebtModel) {
        viewModelScope.launch {
            dao.addDebt(debt)
        }
    }

    companion object {
        fun Factory(dao: DebtDao): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return DebtViewModel(dao) as T
                }
            }
    }

}
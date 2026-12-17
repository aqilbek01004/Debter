package com.example.myapplication.activity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(private val dao: NoteDao) : ViewModel() {

    init {
        viewModelScope.launch {
            if (dao.count() == 0) {
                dao.insertAll(notes)
            }
        }
    }

    val notesList: StateFlow<List<NotesModel>> = dao.getAll()
        .stateIn(
            viewModelScope,
            SharingStarted.Companion.WhileSubscribed(5_000),
            emptyList()
        )

    fun onChecked(id: Int) {
        val note = notesList.value.find {
            it.id == id
        }
        if (note == null) return
        viewModelScope.launch {
            dao.update(
                note.copy(
                    isDone = !note.isDone
                )
            )
        }
    }

    fun onAdd(title: String, description: String) {
        if (title.isBlank() || description.isBlank()) return
        val note = NotesModel(title = title, description = description)
        viewModelScope.launch {
            dao.addNote(note)
        }
    }

    companion object {
        fun Factory(dao: NoteDao): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return NotesViewModel(dao) as T
                }
            }
    }

}
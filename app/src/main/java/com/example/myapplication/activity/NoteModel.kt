package com.example.myapplication.activity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Notes")
data class NotesModel(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val isDone: Boolean = false
)

val notes = listOf<NotesModel>(
    NotesModel(
        title = "Study kotlin",
        description = "Learn Jetpack Compose",
        isDone = false,
    ),
    NotesModel(
        title = "Read a book",
        description = "Read 20 pages",
        isDone = false,
    ),
    NotesModel(
        title = "Homework",
        description = "Finish math exercise",
        isDone = false,
    ),
    NotesModel(
        title = "Drink water",
        description = "Drink 2 liters",
        isDone = false,
    ),
    NotesModel(
        title = "Sleep early",
        description = "Go to bed at 10 PM",
        isDone = true,
    ),
    NotesModel(
        title = "Buy milk",
        description = "Go to the shop",
        isDone = false,
    ),
    NotesModel(
        title = "Run",
        description = "Run for 15 minutes",
        isDone = true,
    ),
    NotesModel(
        title = "Clean desk",
        description = "Tidy up books",
        isDone = false,
    ),
)
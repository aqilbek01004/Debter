package com.example.myapplication.activity

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM Notes")
    fun getAll(): Flow<List<NotesModel>>

    @Insert
    suspend fun insertAll(notes: List<NotesModel>)

    @Update
    suspend fun update(note: NotesModel)

    @Query("SELECT COUNT(*) FROM Notes")
    suspend fun count(): Int

    @Query("SELECT * FROM Notes WHERE id = :id")
    fun getById(id: Int): Flow<NotesModel?>

    @Insert
    suspend fun addNote(note: NotesModel)
}
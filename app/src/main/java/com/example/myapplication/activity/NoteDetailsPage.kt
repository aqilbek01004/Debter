package com.example.myapplication.activity

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController


@Composable
fun NoteDetailsPage(id: Int, navController: NavController) {
    val context = LocalContext.current
    val note by remember(id, context) {
        AppDatabase.getInstance(context).noteDao().getById(id)
    }.collectAsStateWithLifecycle(initialValue = null)
    val currentNote = note
    if (currentNote == null) Text("Note not found")
    else Column() {
        Text(currentNote.title, fontSize = 50.sp)
        Button(
            onClick = {
                navController.popBackStack()
            }
        ) { Text("Back") }
    }
}
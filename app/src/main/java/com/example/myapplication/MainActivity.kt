package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.draw
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.myapplication.activity.AddPage
import com.example.myapplication.activity.AppNavigation
import com.example.myapplication.activity.NotesModel
import com.example.myapplication.activity.NotesViewModel
import com.example.myapplication.activity.TodoDetails

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Box(modifier = Modifier.fillMaxSize().background(Color.Gray).padding(start = 50.dp, top = 100.dp)) {
                Canvas(modifier = Modifier.size(100.dp)) {
                    drawRect(
                        color = Color.Blue,
                        topLeft = Offset(20f, 10f),
                        size = Size(width = 1200f, height = 250f)
                    )
                    drawCircle(
                        color = Color.White,
                        center = Offset(120f, 125f),
                        radius = 60f
                    )
                    drawCircle(
                        color = Color.Blue,
                        center = Offset(130f, 125f),
                        radius = 50f
                    )
                    drawRect(
                        color = Color.Red,
                        topLeft = Offset(20f, 250f),
                        size = Size(width = 1200f, height = 20f)
                    )
                    drawRect(
                        color = Color.White,
                        topLeft = Offset(20f, 270f),
                        size = Size(width = 1200f, height = 250f)
                    )
                    drawRect(
                        color = Color.Red,
                        topLeft = Offset(20f, 500f),
                        size = Size(width = 1200f, height = 20f)
                    )
                    drawRect(
                        color = Color.Green,
                        topLeft = Offset(20f, 520f),
                        size = Size(width = 1200f, height = 250f)
                    )
                }
            }
        }
    }
}


@Composable
fun MainPage(navController: NavController, viewModel: NotesViewModel) {

    val notesList by viewModel.notesList.collectAsStateWithLifecycle()
    var selectedTab by rememberSaveable { mutableStateOf(NotesTabs.HOME) }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedTab == NotesTabs.HOME,
                        onClick = { selectedTab = NotesTabs.HOME },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) }
                    )

                    NavigationBarItem(
                        selected = selectedTab == NotesTabs.COMPLETED,
                        onClick = { selectedTab = NotesTabs.COMPLETED },
                        icon = {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null
                            )
                        }
                    )

                    NavigationBarItem(
                        selected = selectedTab == NotesTabs.PROFILE,
                        onClick = { selectedTab = NotesTabs.PROFILE },
                        icon = { Icon(Icons.Default.Person, contentDescription = null) }
                    )
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    navController.navigate(AddPage)
                }) {
                    Icon(Icons.Default.Add, contentDescription = null)
                }
            }
        ) { innerPadding ->

            Column(modifier = Modifier.padding(innerPadding)) {
                when (selectedTab) {
                    NotesTabs.HOME -> NotesPage(
                        notes = notesList,
                        checked = { viewModel.onChecked(it) },
                        navController
                    )

                    NotesTabs.COMPLETED -> NotesPage(
                        notes = notesList.filter { it.isDone },
                        checked = { viewModel.onChecked(it) },
                        navController
                    )

                    NotesTabs.PROFILE -> ProfilePage()
                }
            }
        }
    }
}

@Composable
fun NotesPage(
    notes: List<NotesModel>,
    checked: (Int) -> Unit,
    navController: NavController
) {
    LazyColumn(contentPadding = PaddingValues(bottom = 80.dp)) {
        items(items = notes) {
            NotesCard(
                note = it,
                checked = checked,
                navController
            )
        }
    }
}

@Composable
fun ProfilePage() {
    Text("My Profile", modifier = Modifier.padding(24.dp))
}

@Composable
fun NotesCard(
    note: NotesModel,
    checked: (Int) -> Unit,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable {
                navController.navigate(TodoDetails(id = note.id))
            }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(note.title)
                Text(note.description)
            }

            Checkbox(
                checked = note.isDone,
                onCheckedChange = {
                    checked(note.id)
                }
            )
        }
    }
}


enum class NotesTabs {
    HOME, COMPLETED, PROFILE
}
package com.example.myapplication.activity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.MainPage
import kotlinx.serialization.Serializable

@Serializable
object MainPageNav

@Serializable
object AddPage


@Serializable
data class TodoDetails(
    val id: Int
)


@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val factory = remember(context) {
        NotesViewModel.Companion.Factory(
            AppDatabase.Companion.getInstance(context).noteDao()
        )
    }
    val viewModel: NotesViewModel = viewModel(factory = factory)
    NavHost(
        navController,
        startDestination = MainPageNav
    ) {
        composable<MainPageNav> {
            MainPage(navController = navController, viewModel = viewModel)
        }
        composable<TodoDetails> { backstackEntry ->
            val route = backstackEntry.toRoute<TodoDetails>()
            NoteDetailsPage(route.id, navController)
        }
        composable<AddPage> {
            AddNotePage(onBackClick = {
                navController.popBackStack()
            }, viewModel = viewModel)
        }
    }
}
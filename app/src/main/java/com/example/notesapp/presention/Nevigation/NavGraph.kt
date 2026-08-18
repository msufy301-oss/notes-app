package com.example.notesapp.presention.Nevigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.notesapp.data.local.Repositry.Repository
import com.example.notesapp.presention.Screens.AddNoteScreen.AddNoteScreen
import com.example.notesapp.presention.Screens.AddNoteScreen.AddNoteViewModel
import com.example.notesapp.presention.Screens.HomeScreen.HomeScreen
import com.example.notesapp.presention.Screens.HomeScreen.HomeViewModel
import com.example.notesapp.presention.Screens.UpdateNote.UpdateNoteScreen
import com.example.notesapp.presention.Screens.UpdateNote.UpdateNoteViewModel

@Composable
fun NavGraph(repository: Repository) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HomeScreen
    )
    {


        composable<Routes.HomeScreen> {

            val viewModel: HomeViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        HomeViewModel(repository)
                    }
                }
            )

            val notes by viewModel.notes.collectAsStateWithLifecycle()

            HomeScreen(
                notes = notes,
                onFabClick = {
                    navController.navigate(Routes.AddNoteScreen)
                },
                onNoteDelete = { noteEntity ->
                    viewModel.deleteNotes(noteEntity)

                },
                onNoteClick = { noteEntity ->
                    navController.navigate(
                        Routes.UpdateNoteScreen(
                            noteEntity.id,
                            noteEntity.title,
                            noteEntity.content
                        )
                    )
                }
            )
        }


        composable<Routes.AddNoteScreen> {

            val viewModel: AddNoteViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        AddNoteViewModel(repository)
                    }
                }
            )

            AddNoteScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { title, content ->
                    viewModel.addNote(title, content)
                }
            )


        }


        composable<Routes.UpdateNoteScreen> { backStackEntry ->
            val data = backStackEntry.toRoute<Routes.UpdateNoteScreen>()

            val viewModel: UpdateNoteViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        UpdateNoteViewModel(repository)
                    }
                }

            )

            UpdateNoteScreen(
                id = data.id,
                title = data.title,
                content = data.content,
                onBackClick = { navController.popBackStack() },
                onSaveClick = { noteEntity ->
                    viewModel.updateNote(noteEntity)
                }
            )

        }
    }
}



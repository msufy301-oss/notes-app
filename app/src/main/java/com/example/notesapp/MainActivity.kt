package com.example.notesapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.notesapp.data.local.AppDatabase
import com.example.notesapp.data.local.Repositry.Repository
import com.example.notesapp.presention.Nevigation.NavGraph
import com.example.notesapp.ui.theme.NotesAppTheme

class MainActivity : ComponentActivity() {
    val database by lazy { AppDatabase.getInstance(this)}
    val dao by lazy {   database.dao()}
    val repository by lazy { Repository(dao) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotesAppTheme {
NavGraph(repository)


            }
        }

    }
}
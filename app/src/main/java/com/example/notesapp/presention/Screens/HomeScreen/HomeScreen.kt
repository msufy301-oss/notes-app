package com.example.notesapp.presention.Screens.HomeScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.notesapp.data.local.NoteEntity
import com.example.notesapp.ui.icons.add
import com.example.notesapp.ui.icons.delete

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    notes: List<NoteEntity>,
    onFabClick: () -> Unit,
    onNoteDelete: (NoteEntity) -> Unit,
    onNoteClick: (NoteEntity) -> Unit
) {


    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Notes App") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onFabClick) {
                Icon(imageVector = add, contentDescription = " Add Note")
            }
        }
    )

    { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 8.dp)
        ) {

            items(notes) { note ->
                ListItem(
                    headlineContent = { Text(note.title) },
                    supportingContent = { Text(note.content) },
                    trailingContent = {
                        IconButton(onClick = { onNoteDelete(note) })
                        {
                            Icon(
                                imageVector = delete, contentDescription = "Delete Note", tint = Color.Red
                            )
                        }
                    },
                    modifier = Modifier.clickable {
                        onNoteClick(note)
                    }
                )

            }


        }
    }
}
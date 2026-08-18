package com.example.notesapp.presention.Screens.UpdateNote

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.data.local.NoteEntity
import com.example.notesapp.ui.icons.arrow_back
import com.example.notesapp.ui.icons.check_small

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun UpdateNoteScreen(
    id: Long,
    title: String,
    content: String,
    onBackClick: () -> Unit,
    onSaveClick: (NoteEntity) -> Unit
) {
    val titleState = rememberTextFieldState(title)
    val contentState = rememberTextFieldState(content)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Note") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = arrow_back, contentDescription = "Back")
                    }
                }


            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = {
                val note = NoteEntity(
                    id = id,
                    title = titleState.text.toString(),
                    content = contentState.text.toString(),
                )

                onSaveClick(note)
                onBackClick()
            }) {
                Icon(imageVector = check_small, contentDescription = "Update Note")

            }
        }


    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(8.dp)
        ) {

            OutlinedTextField(
                state = titleState,
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth(),
                lineLimits = TextFieldLineLimits.SingleLine,
                textStyle = MaterialTheme.typography.titleMedium
            )

            OutlinedTextField(
                state = contentState,
                label = { Text("Content") },
                modifier = Modifier.fillMaxSize(),

                )


        }
    }
}
























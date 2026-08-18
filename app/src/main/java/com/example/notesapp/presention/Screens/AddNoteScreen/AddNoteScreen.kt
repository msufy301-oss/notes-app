package com.example.notesapp.presention.Screens.AddNoteScreen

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
import com.example.notesapp.ui.icons.arrow_back
import com.example.notesapp.ui.icons.check_small

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteScreen(
    onBackClick: () -> Unit,
    onSaveClick: (String, String) -> Unit
) {
    val titleState = rememberTextFieldState()
    val contentState = rememberTextFieldState()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Note") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = arrow_back, contentDescription = "Back")
                    }
                }


            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = {
                onSaveClick(
                    titleState.text.toString(),
                    contentState.text.toString()
                )
                onBackClick()
            }) {
                Icon(imageVector = check_small, contentDescription = "Save")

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
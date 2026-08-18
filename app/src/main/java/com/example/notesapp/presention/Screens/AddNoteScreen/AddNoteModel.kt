package com.example.notesapp.presention.Screens.AddNoteScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.data.local.NoteEntity
import com.example.notesapp.data.local.Repositry.Repository
import kotlinx.coroutines.launch

class AddNoteViewModel(val repository: Repository) : ViewModel() {


    fun addNote(title: String, content: String) {
        val note = NoteEntity(title = title, content = content)
        viewModelScope.launch {
            repository.upsertNotes(note)
        }
    }


}
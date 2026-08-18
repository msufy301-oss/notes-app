package com.example.notesapp.presention.Screens.UpdateNote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.data.local.NoteEntity
import com.example.notesapp.data.local.Repositry.Repository
import kotlinx.coroutines.launch

class UpdateNoteViewModel(
    val repository: Repository,
): ViewModel() {

    fun updateNote(note: NoteEntity) {
viewModelScope.launch {
    repository.upsertNotes(note)
}

    }

}
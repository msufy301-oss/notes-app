package com.example.notesapp.presention.Screens.HomeScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.data.local.NoteEntity
import com.example.notesapp.data.local.Repositry.Repository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class HomeViewModel(
    val repository: Repository,
    ) : ViewModel() {

    val notes = repository.getAllNotes().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun deleteNotes(note: NoteEntity) {
        viewModelScope.launch {
            repository.deleteNotes(note)
        }
    }


}


package com.example.notesapp.data.local.Repositry

import com.example.notesapp.data.local.NoteDao
import com.example.notesapp.data.local.NoteEntity

class Repository(val dao: NoteDao) {

    fun getAllNotes() = dao.getNotes()

    suspend fun upsertNotes(note: NoteEntity) =dao.upsertNote(note)
     suspend fun deleteNotes(note: NoteEntity) =dao.deleteNote(note)



}
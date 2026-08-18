package com.example.notesapp.presention.Nevigation

import kotlinx.serialization.Serializable


@Serializable
sealed interface Routes {
    @Serializable
    object HomeScreen : Routes

    @Serializable
    object AddNoteScreen : Routes

    @Serializable
    data class UpdateNoteScreen(
        val id: Long,
        val title: String,
        val content: String
    ) : Routes

}
package pl.pbiel.aplikacja3

import androidx.compose.runtime.mutableStateListOf

object NoteRepository {

    val notes = mutableStateListOf<String>()

    fun addNote(note: String) {
        notes.add(note)
    }

    fun removeNote(note: String) {
        notes.remove(note)
    }
}
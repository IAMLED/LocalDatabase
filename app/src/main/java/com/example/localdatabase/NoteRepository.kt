package com.example.localdatabase

import kotlinx.coroutines.flow.Flow


// This acts as the bridge between DAO and ViewModel.
class NoteRepository(private val dao: NoteDao) {
    val allNotes: Flow<List<Note>> = dao.getAllNotes()

    suspend fun addNote(note: Note) {
        dao.insertNote(note)
    }

    suspend fun delete(note: Note) {
        dao.deleteNote(note)
    }

    suspend fun clearAll() {
        dao.deleteAllNotes()
    }
}
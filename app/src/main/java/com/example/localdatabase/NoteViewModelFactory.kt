package com.example.localdatabase

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class NoteViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
       return if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            NoteViewModel(repository) as T
        }else {
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
package com.example.lab6.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lab6.data.Task
import com.example.lab6.repository.AppRepository
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = AppRepository(application, viewModelScope)
    
    // LiveData for tasks
    val tasks: LiveData<List<Task>> = repository.getAllTasks()
    
    // LiveData for user name
    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName
    
    // LiveData for note
    private val _note = MutableLiveData<String>()
    val note: LiveData<String> = _note
    
    // LiveData for messages
    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message
    
    init {
        loadUserName()
        loadNote()
    }
    
    // SharedPreferences operations
    fun saveUserName(name: String) {
        repository.saveUserName(name)
        _userName.value = name
    }
    
    fun loadUserName() {
        _userName.value = repository.getUserName()
    }
    
    fun clearUserName() {
        repository.clearUserName()
        _userName.value = ""
    }
    
    // Task operations
    fun addTask(title: String, description: String) {
        if (title.isNotBlank()) {
            repository.insertTask(title, description)
        }
    }
    
    fun deleteTask(task: Task) {
        repository.deleteTask(task)
    }
    
    // Note operations
    fun saveNote(note: String) {
        viewModelScope.launch {
            repository.saveNote(note)
                .onSuccess {
                    _note.value = note
                    _message.value = "Note saved successfully!"
                }
                .onFailure { error ->
                    _message.value = "Error saving note: ${error.message}"
                }
        }
    }
    
    fun loadNote() {
        viewModelScope.launch {
            repository.loadNote()
                .onSuccess { loadedNote ->
                    _note.value = loadedNote
                }
                .onFailure {
                    _note.value = ""
                }
        }
    }
    
    fun deleteNote() {
        viewModelScope.launch {
            repository.deleteNote()
                .onSuccess {
                    _note.value = ""
                    _message.value = "Note deleted successfully!"
                }
                .onFailure { error ->
                    _message.value = "Error deleting note: ${error.message}"
                }
        }
    }
    
    fun clearMessage() {
        _message.value = null
    }
}

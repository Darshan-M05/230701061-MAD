package com.example.lab6.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import com.example.lab6.data.Task
import com.example.lab6.data.TaskDao
import com.example.lab6.data.TaskDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException

class AppRepository(
    context: Context,
    private val scope: CoroutineScope
) {
    // SharedPreferences
    private val sharedPrefs: SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    
    // Room Database
    private val taskDao: TaskDao
    
    // Context for file operations
    private val appContext: Context = context.applicationContext
    
    init {
        val database = TaskDatabase.getDatabase(context, scope)
        taskDao = database.taskDao()
    }
    
    // SharedPreferences operations
    fun saveUserName(name: String) {
        sharedPrefs.edit()
            .putString("user_name", name)
            .apply()
    }
    
    fun getUserName(): String {
        return sharedPrefs.getString("user_name", "") ?: ""
    }
    
    fun clearUserName() {
        sharedPrefs.edit()
            .remove("user_name")
            .apply()
    }
    
    // Room Database operations
    fun getAllTasks(): LiveData<List<Task>> {
        return taskDao.getAllTasks()
    }
    
    fun insertTask(title: String, description: String) {
        scope.launch {
            taskDao.insertTask(Task(title = title, description = description))
        }
    }
    
    fun deleteTask(task: Task) {
        scope.launch {
            taskDao.deleteTask(task)
        }
    }
    
    // Internal Storage operations
    suspend fun saveNote(note: String): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val file = File(appContext.filesDir, "user_note.txt")
                file.writeText(note)
                Result.success(Unit)
            } catch (e: IOException) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun loadNote(): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val file = File(appContext.filesDir, "user_note.txt")
                if (file.exists()) {
                    val note = file.readText()
                    Result.success(note)
                } else {
                    Result.failure(Exception("Note file does not exist"))
                }
            } catch (e: IOException) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun deleteNote(): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val file = File(appContext.filesDir, "user_note.txt")
                if (file.exists()) {
                    file.delete()
                }
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}

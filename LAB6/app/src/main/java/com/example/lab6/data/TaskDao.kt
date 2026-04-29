package com.example.lab6.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY timestamp DESC")
    fun getAllTasks(): LiveData<List<Task>>
    
    @Insert
    suspend fun insertTask(task: Task): Long
    
    @Delete
    suspend fun deleteTask(task: Task)
    
    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()
}

package com.example.lab9.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.lab9.data.Goal
import com.example.lab9.data.GoalDatabase
import com.example.lab9.data.GoalRepository
import kotlinx.coroutines.delay

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        return try {
            // Simulate network delay
            delay(2000)

            val database = GoalDatabase.getDatabase(applicationContext)
            val repository = GoalRepository(database.goalDao())

            val newGoal = Goal(
                title = "New Goal Sync",
                description = "This goal was added in the background by Work Manager."
            )
            repository.insert(newGoal)

            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}

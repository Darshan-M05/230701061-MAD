package com.example.lab4

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private var timerTextView: TextView? = null
    private var startButton: Button? = null
    private var pauseButton: Button? = null
    private var stopButton: Button? = null
    private var lifecycleLogTextView: TextView? = null
    
    private var handler = Handler(Looper.getMainLooper())
    private var startTime = 0L
    private var timeInMillis = 0L
    private var isRunning = false
    private var lifecycleEvents = mutableListOf<String>()
    
    companion object {
        private const val TAG = "MainActivity"
    }

    private val runnable = object : Runnable {
        override fun run() {
            if (isRunning) {
                timeInMillis = SystemClock.elapsedRealtime() - startTime
                updateTimeDisplay()
                handler.postDelayed(this, 10)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logLifecycleEvent("onCreate")
        setContentView(R.layout.activity_main)
        
        setupViews()
        setupClickListeners()
    }

    override fun onStart() {
        super.onStart()
        logLifecycleEvent("onStart")
    }

    override fun onResume() {
        super.onResume()
        logLifecycleEvent("onResume")
    }

    override fun onPause() {
        super.onPause()
        logLifecycleEvent("onPause")
    }

    override fun onStop() {
        super.onStop()
        logLifecycleEvent("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        logLifecycleEvent("onDestroy")
        handler.removeCallbacks(runnable)
    }

    override fun onRestart() {
        super.onRestart()
        logLifecycleEvent("onRestart")
    }

    private fun setupViews() {
        try {
            timerTextView = findViewById(R.id.timerTextView)
            startButton = findViewById(R.id.startButton)
            pauseButton = findViewById(R.id.pauseButton)
            stopButton = findViewById(R.id.stopButton)
            lifecycleLogTextView = findViewById(R.id.lifecycleLogTextView)
            
            updateTimeDisplay()
            updateLifecycleLog()
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up views", e)
        }
    }

    private fun setupClickListeners() {
        startButton?.setOnClickListener {
            startTimer()
        }
        
        pauseButton?.setOnClickListener {
            pauseTimer()
        }
        
        stopButton?.setOnClickListener {
            stopTimer()
        }
    }

    private fun startTimer() {
        if (!isRunning) {
            startTime = SystemClock.elapsedRealtime() - timeInMillis
            isRunning = true
            handler.post(runnable)
            logLifecycleEvent("Timer started")
        }
    }

    private fun pauseTimer() {
        if (isRunning) {
            isRunning = false
            handler.removeCallbacks(runnable)
            logLifecycleEvent("Timer paused")
        }
    }

    private fun stopTimer() {
        isRunning = false
        handler.removeCallbacks(runnable)
        timeInMillis = 0L
        updateTimeDisplay()
        logLifecycleEvent("Timer stopped and reset")
    }

    private fun updateTimeDisplay() {
        try {
            val seconds = (timeInMillis / 1000) % 60
            val minutes = (timeInMillis / (1000 * 60)) % 60
            val hours = (timeInMillis / (1000 * 60 * 60)) % 24
            val milliseconds = (timeInMillis % 1000) / 10
            
            val time = String.format(Locale.getDefault(), "%02d:%02d:%02d.%02d", hours, minutes, seconds, milliseconds)
            timerTextView?.text = time
        } catch (e: Exception) {
            Log.e(TAG, "Error updating time display", e)
        }
    }

    private fun logLifecycleEvent(event: String) {
        val timestamp = System.currentTimeMillis()
        val logEntry = "[$timestamp] $event"
        lifecycleEvents.add(logEntry)
        Log.d(TAG, logEntry)
        
        if (lifecycleEvents.size > 20) {
            lifecycleEvents.removeAt(0)
        }
        
        updateLifecycleLog()
    }

    private fun updateLifecycleLog() {
        try {
            val logText = lifecycleEvents.joinToString("\n")
            lifecycleLogTextView?.text = logText
        } catch (e: Exception) {
            Log.e(TAG, "Error updating lifecycle log", e)
        }
    }
}
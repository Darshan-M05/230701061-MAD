package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab1.ui.theme.LAB1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LAB1Theme {
                LayoutExperiment()
            }
        }
    }
}

@Composable
fun LayoutExperiment() {
    var showLine by remember { mutableStateOf(true) }
    var showCircle by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "EXPERIMENT 2",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "LAYOUT",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.LightGray.copy(alpha = 0.3f))
        ) {
            val canvasWidth = size.width
            val canvasHeight = size.height

            if (showLine) {
                drawLine(
                    color = Color.Blue,
                    start = Offset(50f, canvasHeight / 2),
                    end = Offset(canvasWidth - 50f, canvasHeight / 2),
                    strokeWidth = 5f
                )
            }

            if (showCircle) {
                drawCircle(
                    color = Color.Red,
                    center = Offset(canvasWidth / 2, canvasHeight / 2),
                    radius = 50f,
                    style = Stroke(width = 5f)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = { showLine = !showLine },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (showLine) MaterialTheme.colorScheme.primary 
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Text("Line")
            }
            
            Button(
                onClick = { showCircle = !showCircle },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (showCircle) MaterialTheme.colorScheme.primary 
                    else MaterialTheme.colorScheme.surface
                )
            ) {
                Text("Circle")
            }
        }

        Button(
            onClick = { 
                showLine = true
                showCircle = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Show All")
        }

        Button(
            onClick = { 
                showLine = false
                showCircle = false
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Clear All")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutExperimentPreview() {
    LAB1Theme {
        LayoutExperiment()
    }
}
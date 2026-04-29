package com.example.lab10.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorScreen(onBack: () -> Unit) {
    var red by remember { mutableStateOf(0.1f) }
    var green by remember { mutableStateOf(0.3f) }
    var blue by remember { mutableStateOf(0.7f) }
    
    val currentColor = Color(red, green, blue)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Color Theory") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = currentColor)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "#${Integer.toHexString(currentColor.toArgb()).uppercase().takeLast(6)}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = if ((red + green + blue) > 1.5f) Color.Black else Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text("Interactive RGB Mixer", style = MaterialTheme.typography.titleLarge)
            
            Spacer(modifier = Modifier.height(16.dp))

            ColorSlider("Red", red, Color.Red) { red = it }
            ColorSlider("Green", green, Color.Green) { green = it }
            ColorSlider("Blue", blue, Color.Blue) { blue = it }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Principles of Color:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )
            
            BulletPoint("Primary Colors: Red, Green, Blue (Digital)")
            BulletPoint("Harmony: Complementary colors create high contrast.")
            BulletPoint("Accessibility: Ensure text contrast ratios are met (WCAG).")
        }
    }
}

@Composable
fun ColorSlider(label: String, value: Float, tint: Color, onValueChange: (Float) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label)
            Text("${(value * 255).toInt()}")
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            colors = SliderDefaults.colors(
                thumbColor = tint,
                activeTrackColor = tint
            )
        )
    }
}

@Composable
fun BulletPoint(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text("•", modifier = Modifier.padding(end = 8.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}

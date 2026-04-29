package com.example.lab10.screens

import androidx.compose.animation.*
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
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun LayoutScreen(onBack: () -> Unit) {
    var paddingValue by remember { mutableStateOf(16f) }
    var alignment by remember { mutableStateOf(Alignment.CenterHorizontally) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Layout & Spacing") },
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
            Text(
                "Visualize Padding & Alignment",
                style = MaterialTheme.typography.titleLarge
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            // Sandbox Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
                    .padding(paddingValue.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = alignment,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            modifier = Modifier.size(60.dp),
                            color = MaterialTheme.colorScheme.primary,
                            shadowElevation = 4.dp,
                            shape = RoundedCornerShape(8.dp)
                        ) {}
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text("Padding: ${paddingValue.toInt()}dp")
            Slider(
                value = paddingValue,
                onValueChange = { paddingValue = it },
                valueRange = 0f..64f
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Alignment")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { alignment = Alignment.Start }) { Text("Start") }
                Button(onClick = { alignment = Alignment.CenterHorizontally }) { Text("Center") }
                Button(onClick = { alignment = Alignment.End }) { Text("End") }
            }

            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                "Principles: Consitent margins and padding create rhythm and harmony in the UI.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

package com.example.lab10.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentsScreen(onBack: () -> Unit) {
    var checked by remember { mutableStateOf(true) }
    var sliderValue by remember { mutableStateOf(0.5f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Interactive Components") },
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
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            Section("Buttons") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(onClick = {}) { Text("Filled") }
                    ElevatedButton(onClick = {}) { Text("Elevated") }
                    OutlinedButton(onClick = {}) { Text("Outlined") }
                }
            }

            Section("Toggles & Selection") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = checked, onCheckedChange = { checked = it })
                    Spacer(modifier = Modifier.width(16.dp))
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Spacer(modifier = Modifier.width(16.dp))
                    RadioButton(selected = checked, onClick = { checked = !checked })
                }
            }

            Section("Sliders") {
                Slider(value = sliderValue, onValueChange = { sliderValue = it })
                Text("Value: ${(sliderValue * 100).toInt()}%")
            }

            Section("Cards") {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Card Title", style = MaterialTheme.typography.titleLarge)
                        Text("This is an example of an elevated card component.", style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = {}) { Text("Action") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Section(title: String, content: @Composable () -> Unit) {
    Column {
        Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        content()
        Spacer(modifier = Modifier.height(16.dp))
        Divider()
    }
}

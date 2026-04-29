package com.example.lab10.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TypographyScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Typography") },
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
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                "Hierarchy Matters",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            TypographyExample("Display Large", 57.sp, FontWeight.Normal, MaterialTheme.typography.displayLarge)
            TypographyExample("Headline Medium", 28.sp, FontWeight.SemiBold, MaterialTheme.typography.headlineMedium)
            TypographyExample("Title Large", 22.sp, FontWeight.Medium, MaterialTheme.typography.titleLarge)
            TypographyExample("Body Large (Default)", 16.sp, FontWeight.Normal, MaterialTheme.typography.bodyLarge)
            TypographyExample("Label Small", 11.sp, FontWeight.Medium, MaterialTheme.typography.labelSmall)

            Divider()

            Text(
                "Font Weights & Styles",
                style = MaterialTheme.typography.titleLarge
            )

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Normal", fontWeight = FontWeight.Normal)
                Text("Medium", fontWeight = FontWeight.Medium)
                Text("Bold", fontWeight = FontWeight.Bold)
                Text("Italic", fontStyle = FontStyle.Italic)
            }

            Text(
                "Educational Tip: Use contrast in font size and weight to guide the user's eye to the most important content first.",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun TypographyExample(name: String, size: androidx.compose.ui.unit.TextUnit, weight: FontWeight, style: androidx.compose.ui.text.TextStyle) {
    Column {
        Text(text = name, style = style)
        Text(
            text = "Size: $size • Weight: $weight",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

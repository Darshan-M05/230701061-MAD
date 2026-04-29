package com.example.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab10.screens.HomeScreen
import com.example.lab10.ui.theme.LAB10Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LAB10Theme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen(onNavigate = { route ->
                                navController.navigate(route)
                            })
                        }
                        composable(Screen.Color.route) { 
                            com.example.lab10.screens.ColorScreen(onBack = { navController.popBackStack() })
                        }
                        composable(Screen.Typography.route) {
                            com.example.lab10.screens.TypographyScreen(onBack = { navController.popBackStack() })
                        }
                        composable(Screen.Layout.route) {
                            com.example.lab10.screens.LayoutScreen(onBack = { navController.popBackStack() })
                        }
                        composable(Screen.Components.route) {
                            com.example.lab10.screens.ComponentsScreen(onBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
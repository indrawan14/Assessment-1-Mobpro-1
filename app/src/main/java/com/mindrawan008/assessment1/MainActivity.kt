package com.mindrawan008.assessment1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.mindrawan008.assessment1.ui.screen.MainScreen
import com.mindrawan008.assessment1.ui.theme.Assessment1Theme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mindrawan008.assessment1.ui.screen.AboutScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Assessment1Theme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "main"
                ) {

                    composable("main") {
                        MainScreen(navController)
                    }

                    composable("about") {
                        AboutScreen(navController)
                    }
                }
            }
        }
    }
}
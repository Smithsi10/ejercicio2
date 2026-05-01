package com.example.ejerciciosem6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.ejerciciosem6.navigation.AppNavGraph
import com.example.ejerciciosem6.ui.theme.EjercicioSem6Theme
import com.example.ejerciciosem6.viewmodel.StockViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjercicioSem6Theme {
                val navController = rememberNavController()
                val stockViewModel: StockViewModel = viewModel()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavGraph(
                        navController = navController,
                        viewModel = stockViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
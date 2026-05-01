package com.example.ejerciciosem6.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ejerciciosem6.screens.AgotadoScreen
import com.example.ejerciciosem6.screens.InventarioScreen
import com.example.ejerciciosem6.viewmodel.StockViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: StockViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = InventarioRoute,
        modifier = modifier
    ) {
        composable<InventarioRoute> {
            InventarioScreen(
                viewModel = viewModel,
                onNavigateToAgotado = {
                    navController.navigate(AgotadoRoute) {
                        popUpTo(InventarioRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<AgotadoRoute> {
            AgotadoScreen(
                onReiniciar = {
                    viewModel.reiniciarStock()
                    navController.navigate(InventarioRoute) {
                        popUpTo(AgotadoRoute) { inclusive = true }
                    }
                }
            )
        }
    }
}
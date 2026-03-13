package com.example.assignment3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignment3.ui.screens.HistoryScreen
import com.example.assignment3.ui.screens.MainScreen
import com.example.assignment3.ui.screens.ManagerScreen
import com.example.assignment3.ui.screens.RestockScreen
import com.example.assignment3.viewmodel.CashRegisterViewModel

object Routes {
    const val MAIN = "main"
    const val MANAGER = "manager"
    const val RESTOCK = "restock"
    const val HISTORY = "history"
}

@Composable
fun AppNavGraph(
    viewModel: CashRegisterViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.MAIN
    ) {
        composable(Routes.MAIN) {
            MainScreen(
                viewModel = viewModel,
                onManagerClick = { navController.navigate(Routes.MANAGER) }
            )
        }

        composable(Routes.MANAGER) {
            ManagerScreen(
                onRestockClick = { navController.navigate(Routes.RESTOCK) },
                onHistoryClick = { navController.navigate(Routes.HISTORY) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.RESTOCK) {
            RestockScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.HISTORY) {
            HistoryScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
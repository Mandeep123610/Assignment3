package com.example.assignment3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assignment3.navigation.AppNavGraph
import com.example.assignment3.ui.theme.Assignment3Theme
import com.example.assignment3.viewmodel.CashRegisterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Assignment3Theme {
                val viewModel: CashRegisterViewModel = viewModel()
                AppNavGraph(viewModel = viewModel)
            }
        }
    }
}
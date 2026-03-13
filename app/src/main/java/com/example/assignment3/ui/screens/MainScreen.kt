package com.example.assignment3.ui.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.assignment3.viewmodel.CashRegisterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: CashRegisterViewModel,
    onManagerClick: () -> Unit
) {
    val context = LocalContext.current
    var selectedProduct by remember { mutableStateOf("") }
    var selectedQuantity by remember { mutableIntStateOf(0) }

    val product = viewModel.getProductByName(selectedProduct)
    val totalPrice = if (product != null) product.price * selectedQuantity else 0.0

    fun appendDigit(digit: Int) {
        selectedQuantity =
            if (selectedQuantity == 0) digit
            else (selectedQuantity.toString() + digit.toString()).toInt()
    }

    LaunchedEffect(viewModel.message) {
        if (viewModel.message.isNotBlank()) {
            Toast.makeText(context, viewModel.message, Toast.LENGTH_SHORT).show()
            viewModel.clearMessage()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Cash Register App") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Products")

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                viewModel.products.forEach { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedProduct = item.name }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Name: ${item.name}")
                                Text("Price: ${"%.2f".format(item.price)}")
                            }

                            Column {
                                Text("Stock: ${item.quantity}")
                                if (selectedProduct == item.name) {
                                    Text("Selected")
                                }
                            }
                        }
                    }
                }
            }

            Divider()

            Text("Selected Product: ${if (selectedProduct.isBlank()) "None" else selectedProduct}")
            Text("Select Quantity")

            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    for (i in 1..3) {
                        OutlinedButton(
                            onClick = { appendDigit(i) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$i")
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    for (i in 4..6) {
                        OutlinedButton(
                            onClick = { appendDigit(i) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$i")
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    for (i in 7..9) {
                        OutlinedButton(
                            onClick = { appendDigit(i) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$i")
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = { appendDigit(0) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("0")
                    }

                    OutlinedButton(
                        onClick = { selectedQuantity = 0 },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("C")
                    }
                }
            }

            Text("Selected Quantity: $selectedQuantity")
            Text("Total Price: ${"%.2f".format(totalPrice)}")

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.buyProduct(selectedProduct, selectedQuantity)
                    selectedQuantity = 0
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buy")
            }

            Button(
                onClick = onManagerClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Manager")
            }
        }
    }
}
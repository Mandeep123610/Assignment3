package com.example.assignment3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.assignment3.model.Product
import com.example.assignment3.model.Purchase
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CashRegisterViewModel : ViewModel() {

    var products by mutableStateOf(
        listOf(
            Product("Hats", 5.90, 30),
            Product("Pants", 20.44, 10),
            Product("Shoes", 10.44, 100)
        )
    )
        private set

    var purchases by mutableStateOf(listOf<Purchase>())
        private set

    var message by mutableStateOf("")
        private set

    fun clearMessage() {
        message = ""
    }

    fun buyProduct(productName: String, qty: Int) {
        if (productName.isBlank() || qty <= 0) {
            message = "All fields are required!!!"
            return
        }

        val product = products.find { it.name == productName }
        if (product == null) {
            message = "Please select a product"
            return
        }

        if (qty > product.quantity) {
            message = "No enough quantity in the stock!!!"
            return
        }

        val total = qty * product.price

        products = products.map {
            if (it.name == productName) {
                it.copy(quantity = it.quantity - qty)
            } else {
                it
            }
        }

        val date = SimpleDateFormat(
            "EEE MMM dd HH:mm:ss z yyyy",
            Locale.getDefault()
        ).format(Date())

        purchases = purchases + Purchase(
            name = product.name,
            quantity = qty,
            totalPrice = total,
            purchaseDate = date
        )

        message = "Thank you for your purchase: $qty ${product.name} for ${"%.2f".format(total)}"
    }

    fun restockProduct(productName: String, qty: Int) {
        if (productName.isBlank() || qty <= 0) {
            message = "All fields are required!!!"
            return
        }

        val product = products.find { it.name == productName }
        if (product == null) {
            message = "Please select a product"
            return
        }

        products = products.map {
            if (it.name == productName) {
                it.copy(quantity = it.quantity + qty)
            } else {
                it
            }
        }

        message = "Stock updated!"
    }

    fun getProductByName(name: String): Product? {
        return products.find { it.name == name }
    }
}
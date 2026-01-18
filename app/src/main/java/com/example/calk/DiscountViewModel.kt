package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class DiscountViewModel : ViewModel() {
    var originalPrice by mutableStateOf("")
    var discountPercentage by mutableStateOf("")
    var finalPrice by mutableStateOf("")

    fun calculateDiscount() {
        val price = originalPrice.toDoubleOrNull() ?: 0.0
        val discount = discountPercentage.toDoubleOrNull() ?: 0.0

        if (price > 0 && discount > 0) {
            val savedAmount = price * (discount / 100)
            val discountedPrice = price - savedAmount
            finalPrice = "Final Price: %.2f (You save %.2f)".format(discountedPrice, savedAmount)
        } else {
            finalPrice = "Invalid input"
        }
    }
}

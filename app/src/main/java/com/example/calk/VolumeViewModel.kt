package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class VolumeViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Liters")
    var toUnit by mutableStateOf("Milliliters")
    var result by mutableStateOf("")

    val units = listOf("Liters", "Milliliters", "Gallons", "Pints", "Cups")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0
        val liters = toLiters(1.0, from)
        return fromLiters(liters, to)
    }

    private fun toLiters(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Liters" -> value
            "Milliliters" -> value / 1000
            "Gallons" -> value * 3.78541
            "Pints" -> value * 0.473176
            "Cups" -> value * 0.236588
            else -> 0.0
        }
    }

    private fun fromLiters(valueInLiters: Double, toUnit: String): Double {
        return when (toUnit) {
            "Liters" -> valueInLiters
            "Milliliters" -> valueInLiters * 1000
            "Gallons" -> valueInLiters / 3.78541
            "Pints" -> valueInLiters / 0.473176
            "Cups" -> valueInLiters / 0.236588
            else -> 0.0
        }
    }
}

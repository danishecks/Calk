package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class AreaViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Square Meters")
    var toUnit by mutableStateOf("Square Feet")
    var result by mutableStateOf("")

    val units = listOf("Square Meters", "Square Feet", "Square Inches", "Acres", "Hectares")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0
        val squareMeters = toSquareMeters(1.0, from)
        return fromSquareMeters(squareMeters, to)
    }

    private fun toSquareMeters(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Square Meters" -> value
            "Square Feet" -> value * 0.092903
            "Square Inches" -> value * 0.00064516
            "Acres" -> value * 4046.86
            "Hectares" -> value * 10000.0
            else -> 0.0
        }
    }

    private fun fromSquareMeters(valueInSquareMeters: Double, toUnit: String): Double {
        return when (toUnit) {
            "Square Meters" -> valueInSquareMeters
            "Square Feet" -> valueInSquareMeters / 0.092903
            "Square Inches" -> valueInSquareMeters / 0.00064516
            "Acres" -> valueInSquareMeters / 4046.86
            "Hectares" -> valueInSquareMeters / 10000.0
            else -> 0.0
        }
    }
}

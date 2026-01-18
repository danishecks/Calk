package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class LengthViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Meters")
    var toUnit by mutableStateOf("Centimeters")
    var result by mutableStateOf("")

    val units = listOf("Meters", "Centimeters", "Inches", "Feet", "Kilometers", "Miles")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0

        val meters = toMeters(1.0, from)
        return fromMeters(meters, to)
    }

    private fun toMeters(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Meters" -> value
            "Centimeters" -> value / 100.0
            "Inches" -> value * 0.0254
            "Feet" -> value * 0.3048
            "Kilometers" -> value * 1000.0
            "Miles" -> value * 1609.34
            else -> 0.0
        }
    }

    private fun fromMeters(valueInMeters: Double, toUnit: String): Double {
        return when (toUnit) {
            "Meters" -> valueInMeters
            "Centimeters" -> valueInMeters * 100.0
            "Inches" -> valueInMeters / 0.0254
            "Feet" -> valueInMeters / 0.3048
            "Kilometers" -> valueInMeters / 1000.0
            "Miles" -> valueInMeters / 1609.34
            else -> 0.0
        }
    }
}

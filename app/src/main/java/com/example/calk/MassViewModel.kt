package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class MassViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Kilograms")
    var toUnit by mutableStateOf("Grams")
    var result by mutableStateOf("")

    val units = listOf("Grams", "Kilograms", "Pounds", "Ounces", "Tonnes")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0

        val kilograms = toKilograms(1.0, from)
        return fromKilograms(kilograms, to)
    }

    private fun toKilograms(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Grams" -> value / 1000.0
            "Kilograms" -> value
            "Pounds" -> value * 0.453592
            "Ounces" -> value * 0.0283495
            "Tonnes" -> value * 1000.0
            else -> 0.0
        }
    }

    private fun fromKilograms(valueInKilograms: Double, toUnit: String): Double {
        return when (toUnit) {
            "Grams" -> valueInKilograms * 1000.0
            "Kilograms" -> valueInKilograms
            "Pounds" -> valueInKilograms / 0.453592
            "Ounces" -> valueInKilograms / 0.0283495
            "Tonnes" -> valueInKilograms / 1000.0
            else -> 0.0
        }
    }
}

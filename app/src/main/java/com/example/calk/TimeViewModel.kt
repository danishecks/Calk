package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class TimeViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Seconds")
    var toUnit by mutableStateOf("Minutes")
    var result by mutableStateOf("")

    val units = listOf("Seconds", "Minutes", "Hours", "Days", "Weeks")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0
        val seconds = toSeconds(1.0, from)
        return fromSeconds(seconds, to)
    }

    private fun toSeconds(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Seconds" -> value
            "Minutes" -> value * 60
            "Hours" -> value * 3600
            "Days" -> value * 86400
            "Weeks" -> value * 604800
            else -> 0.0
        }
    }

    private fun fromSeconds(valueInSeconds: Double, toUnit: String): Double {
        return when (toUnit) {
            "Seconds" -> valueInSeconds
            "Minutes" -> valueInSeconds / 60
            "Hours" -> valueInSeconds / 3600
            "Days" -> valueInSeconds / 86400
            "Weeks" -> valueInSeconds / 604800
            else -> 0.0
        }
    }
}

package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class SpeedViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("m/s")
    var toUnit by mutableStateOf("km/h")
    var result by mutableStateOf("")

    val units = listOf("m/s", "km/h", "mph", "knots")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0
        val metersPerSecond = toMetersPerSecond(1.0, from)
        return fromMetersPerSecond(metersPerSecond, to)
    }

    private fun toMetersPerSecond(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "m/s" -> value
            "km/h" -> value / 3.6
            "mph" -> value / 2.237
            "knots" -> value / 1.944
            else -> 0.0
        }
    }

    private fun fromMetersPerSecond(valueInMetersPerSecond: Double, toUnit: String): Double {
        return when (toUnit) {
            "m/s" -> valueInMetersPerSecond
            "km/h" -> valueInMetersPerSecond * 3.6
            "mph" -> valueInMetersPerSecond * 2.237
            "knots" -> valueInMetersPerSecond * 1.944
            else -> 0.0
        }
    }
}

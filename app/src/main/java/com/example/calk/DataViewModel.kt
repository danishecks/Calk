package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class DataViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Megabytes")
    var toUnit by mutableStateOf("Gigabytes")
    var result by mutableStateOf("")

    val units = listOf("Bytes", "Kilobytes", "Megabytes", "Gigabytes", "Terabytes")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val conversionRate = getConversionRate(fromUnit, toUnit)
        val outputValue = input * conversionRate
        result = DecimalFormat("#,##0.######").format(outputValue)
    }

    private fun getConversionRate(from: String, to: String): Double {
        if (from == to) return 1.0
        val bytes = toBytes(1.0, from)
        return fromBytes(bytes, to)
    }

    private fun toBytes(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Bytes" -> value
            "Kilobytes" -> value * 1024
            "Megabytes" -> value * 1024 * 1024
            "Gigabytes" -> value * 1024 * 1024 * 1024
            "Terabytes" -> value * 1024 * 1024 * 1024 * 1024
            else -> 0.0
        }
    }

    private fun fromBytes(valueInBytes: Double, toUnit: String): Double {
        return when (toUnit) {
            "Bytes" -> valueInBytes
            "Kilobytes" -> valueInBytes / 1024
            "Megabytes" -> valueInBytes / (1024 * 1024)
            "Gigabytes" -> valueInBytes / (1024 * 1024 * 1024)
            "Terabytes" -> valueInBytes / (1024 * 1024 * 1024 * 1024)
            else -> 0.0
        }
    }
}

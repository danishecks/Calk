package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class TemperatureViewModel : ViewModel() {
    var inputValue by mutableStateOf("1")
    var fromUnit by mutableStateOf("Celsius")
    var toUnit by mutableStateOf("Fahrenheit")
    var result by mutableStateOf("")

    val units = listOf("Celsius", "Fahrenheit", "Kelvin")

    fun convert() {
        val input = inputValue.toDoubleOrNull() ?: 0.0
        val outputValue = when (fromUnit) {
            "Celsius" -> when (toUnit) {
                "Fahrenheit" -> input * 9 / 5 + 32
                "Kelvin" -> input + 273.15
                else -> input
            }
            "Fahrenheit" -> when (toUnit) {
                "Celsius" -> (input - 32) * 5 / 9
                "Kelvin" -> (input - 32) * 5 / 9 + 273.15
                else -> input
            }
            "Kelvin" -> when (toUnit) {
                "Celsius" -> input - 273.15
                "Fahrenheit" -> (input - 273.15) * 9 / 5 + 32
                else -> input
            }
            else -> 0.0
        }
        result = DecimalFormat("#,##0.##").format(outputValue)
    }
}

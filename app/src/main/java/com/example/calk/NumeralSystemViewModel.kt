package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class NumeralSystemViewModel : ViewModel() {
    var inputValue by mutableStateOf("")
    var fromBase by mutableStateOf("Decimal")
    var toBase by mutableStateOf("Binary")
    var result by mutableStateOf("")

    val bases = listOf("Binary", "Decimal", "Octal", "Hexadecimal")

    fun convert() {
        val input = inputValue
        if (input.isBlank()) {
            result = ""
            return
        }

        try {
            val decimalValue = when (fromBase) {
                "Binary" -> input.toLong(2)
                "Octal" -> input.toLong(8)
                "Decimal" -> input.toLong(10)
                "Hexadecimal" -> input.toLong(16)
                else -> 0L
            }

            result = when (toBase) {
                "Binary" -> decimalValue.toString(2)
                "Octal" -> decimalValue.toString(8)
                "Decimal" -> decimalValue.toString(10)
                "Hexadecimal" -> decimalValue.toString(16).uppercase()
                else -> ""
            }
        } catch (e: NumberFormatException) {
            result = "Invalid input"
        }
    }
}

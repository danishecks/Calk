package com.example.calk

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorViewModel : ViewModel() {
    val displayText = mutableStateOf("0")
    val calculationHistory = mutableStateListOf<String>()

    fun onButtonClick(button: String) {
        when (button) {
            "=" -> {
                try {
                    var expressionText = displayText.value.replace('x', '*').replace('%', '/')
                    val expression = ExpressionBuilder(expressionText).build()
                    val result = expression.evaluate()
                    val formattedResult = if (result % 1.0 == 0.0) {
                        result.toLong().toString()
                    } else {
                        result.toString()
                    }
                    displayText.value = formattedResult
                    calculationHistory.add("$expressionText = $formattedResult")
                } catch (e: Exception) {
                    displayText.value = "Error"
                }
            }
            "C" -> {
                displayText.value = "0"
                calculationHistory.clear()
            }
            "Del" -> {
                if (displayText.value.length > 1) {
                    displayText.value = displayText.value.dropLast(1)
                } else {
                    displayText.value = "0"
                }
            }
            else -> {
                if (displayText.value == "0") {
                    displayText.value = button
                } else {
                    displayText.value += button
                }
            }
        }
    }
}

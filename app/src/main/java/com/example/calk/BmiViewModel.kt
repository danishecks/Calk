package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("")
    var weight by mutableStateOf("")
    var bmiResult by mutableStateOf("")

    fun calculateBmi() {
        val heightMeters = height.toDoubleOrNull()?.div(100) ?: 0.0
        val weightKg = weight.toDoubleOrNull() ?: 0.0

        if (heightMeters > 0 && weightKg > 0) {
            val bmi = weightKg / (heightMeters * heightMeters)
            bmiResult = "Your BMI is %.2f".format(bmi)
        } else {
            bmiResult = "Invalid input"
        }
    }
}

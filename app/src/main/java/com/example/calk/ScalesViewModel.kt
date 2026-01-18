package com.example.calk

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.AspectRatio
import androidx.compose.material.icons.filled.DataUsage
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel

data class ConversionCategory(
    val name: String,
    val icon: ImageVector
)

class ScalesViewModel : ViewModel() {
    val categories = listOf(
        ConversionCategory("Area", Icons.Default.AspectRatio),
        ConversionCategory("BMI", Icons.Default.AccessibilityNew),
        ConversionCategory("Data", Icons.Default.DataUsage),
        ConversionCategory("Discount", Icons.Default.LocalOffer),
        ConversionCategory("Length", Icons.Default.Straighten),
        ConversionCategory("Mass", Icons.Default.Scale),
        ConversionCategory("Numeral system", Icons.Default.Numbers),
        ConversionCategory("Speed", Icons.Default.Speed),
        ConversionCategory("Temperature", Icons.Default.Thermostat),
        ConversionCategory("Time", Icons.Default.Schedule),
        ConversionCategory("Volume", Icons.Default.LocalDrink)
    )
}

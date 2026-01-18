package com.example.calk

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun ScalesScreen(navController: NavController, viewModel: ScalesViewModel = viewModel()) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(viewModel.categories) { category ->
            CategoryCard(category = category, navController = navController)
        }
    }
}

@Composable
fun CategoryCard(category: ConversionCategory, navController: NavController) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .clickable { 
                when (category.name) {
                    "Area" -> navController.navigate("area")
                    "BMI" -> navController.navigate("bmi")
                    "Data" -> navController.navigate("data")
                    "Discount" -> navController.navigate("discount")
                    "Length" -> navController.navigate("length")
                    "Mass" -> navController.navigate("mass")
                    "Numeral system" -> navController.navigate("numeral")
                    "Speed" -> navController.navigate("speed")
                    "Temperature" -> navController.navigate("temperature")
                    "Time" -> navController.navigate("time")
                    "Volume" -> navController.navigate("volume")
                }
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(imageVector = category.icon, contentDescription = category.name)
            Text(text = category.name, textAlign = TextAlign.Center)
        }
    }
}

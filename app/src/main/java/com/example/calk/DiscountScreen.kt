package com.example.calk

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DiscountScreen(viewModel: DiscountViewModel = viewModel()) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = viewModel.originalPrice,
            onValueChange = { viewModel.originalPrice = it },
            label = { Text("Original Price") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = viewModel.discountPercentage,
            onValueChange = { viewModel.discountPercentage = it },
            label = { Text("Discount (%)") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { viewModel.calculateDiscount() }) {
            Text("Calculate")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(viewModel.finalPrice)
    }
}

package com.example.calk

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ForexScreen(viewModel: ForexViewModel = viewModel()) {
    var fromExpanded by remember { mutableStateOf(false) }
    var toExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = viewModel.amount,
            onValueChange = { viewModel.amount = it },
            label = { Text("Amount") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Column {
                Button(onClick = { fromExpanded = true }) {
                    Text(viewModel.fromCurrency)
                }
                DropdownMenu(expanded = fromExpanded, onDismissRequest = { fromExpanded = false }) {
                    viewModel.currencies.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                viewModel.fromCurrency = it
                                fromExpanded = false
                            }
                        )
                    }
                }
            }

            Text(" to ", modifier = Modifier.align(Alignment.CenterVertically))

            Column {
                Button(onClick = { toExpanded = true }) {
                    Text(viewModel.toCurrency)
                }
                DropdownMenu(expanded = toExpanded, onDismissRequest = { toExpanded = false }) {
                    viewModel.currencies.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                viewModel.toCurrency = it
                                toExpanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.convert() }) {
            Text("Convert")
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.convertedAmount?.let {
            Text(text = "$it ${viewModel.toCurrency}", fontSize = 24.sp)
        }

        viewModel.error?.let {
            Text(text = it, color = Color.Red, fontSize = 16.sp)
        }
    }
}

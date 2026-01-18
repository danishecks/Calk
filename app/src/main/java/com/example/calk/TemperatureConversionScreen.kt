package com.example.calk

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TemperatureConversionScreen(viewModel: TemperatureViewModel = viewModel()) {
    var fromExpanded by remember { mutableStateOf(false) }
    var toExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = viewModel.inputValue,
            onValueChange = { viewModel.inputValue = it },
            label = { Text("Enter Value") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Column {
                Button(onClick = { fromExpanded = true }) {
                    Text(viewModel.fromUnit)
                }
                DropdownMenu(expanded = fromExpanded, onDismissRequest = { fromExpanded = false }) {
                    viewModel.units.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                viewModel.fromUnit = it
                                fromExpanded = false
                            }
                        )
                    }
                }
            }

            Text(" to ", modifier = Modifier.align(Alignment.CenterVertically))

            Column {
                Button(onClick = { toExpanded = true }) {
                    Text(viewModel.toUnit)
                }
                DropdownMenu(expanded = toExpanded, onDismissRequest = { toExpanded = false }) {
                    viewModel.units.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                viewModel.toUnit = it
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

        Text(viewModel.result)
    }
}

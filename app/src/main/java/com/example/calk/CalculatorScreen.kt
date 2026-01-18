package com.example.calk

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

private val Orange = Color(0xFFFFA500)

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel = viewModel()) {
    val displayText = viewModel.displayText.value
    val calculationHistory = viewModel.calculationHistory

    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        // Display
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.BottomEnd) {
            Column(horizontalAlignment = Alignment.End) {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    reverseLayout = true
                ) {
                    items(calculationHistory) { calculation ->
                        Text(
                            text = calculation,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }
                }
                Text(
                    text = displayText, 
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 48.sp
                )
            }
        }

        HorizontalDivider(color = Color.Gray, thickness = 1.dp)

        // Buttons
        Column(modifier = Modifier.weight(2f)) {
            Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                CalculatorButton("C", viewModel)
                CalculatorButton("(", viewModel)
                CalculatorButton(")", viewModel)
                CalculatorButton("/", viewModel)
            }
            Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                CalculatorButton("7", viewModel)
                CalculatorButton("8", viewModel)
                CalculatorButton("9", viewModel)
                CalculatorButton("*", viewModel)
            }
            Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                CalculatorButton("4", viewModel)
                CalculatorButton("5", viewModel)
                CalculatorButton("6", viewModel)
                CalculatorButton("-", viewModel)
            }
            Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                CalculatorButton("1", viewModel)
                CalculatorButton("2", viewModel)
                CalculatorButton("3", viewModel)
                CalculatorButton("+", viewModel)
            }
            Row(modifier = Modifier.fillMaxWidth().weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                CalculatorButton("0", viewModel)
                CalculatorButton(".", viewModel)
                CalculatorButton("Del", viewModel)
                CalculatorButton("=", viewModel)
            }
        }
    }
}

@Composable
fun RowScope.CalculatorButton(text: String, viewModel: CalculatorViewModel) {
    val operators = listOf("C", "Del", "*", "(", ")", "+", "-", ".", "/")
    val isEquals = text == "="
    val isDarkTheme = isSystemInDarkTheme()

    if (isEquals) {
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = { viewModel.onButtonClick(text) },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Orange
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
            }
        }
    } else {
        val textColor = if (text in operators) Orange else if (isDarkTheme) Color.White else Color.Black
        Button(
            onClick = { viewModel.onButtonClick(text) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            ),
            modifier = Modifier.weight(1f).fillMaxHeight()
        ) {
            Text(text, color = textColor, fontWeight = FontWeight.Bold, fontSize = 24.sp)
        }
    }
}

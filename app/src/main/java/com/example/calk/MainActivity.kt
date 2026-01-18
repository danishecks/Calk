package com.example.calk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.calk.ui.theme.CalkTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalkTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "main") {
                        composable("main") { TabbedScreen(navController) }
                        composable("area") { AreaConversionScreen() }
                        composable("bmi") { BmiScreen() }
                        composable("data") { DataConversionScreen() }
                        composable("discount") { DiscountScreen() }
                        composable("length") { LengthConversionScreen() }
                        composable("mass") { MassConversionScreen() }
                        composable("numeral") { NumeralSystemScreen() }
                        composable("speed") { SpeedConversionScreen() }
                        composable("temperature") { TemperatureConversionScreen() }
                        composable("time") { TimeConversionScreen() }
                        composable("volume") { VolumeConversionScreen() }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TabbedScreen(navController: NavController) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val coroutineScope = rememberCoroutineScope()

    Column {
        TabRow(
            selectedTabIndex = pagerState.currentPage,
        ) {
            Tab(
                text = { Text("Calculator") },
                selected = pagerState.currentPage == 0,
                onClick = { coroutineScope.launch { pagerState.animateScrollToPage(0) } }
            )
            Tab(
                text = { Text("Scales") },
                selected = pagerState.currentPage == 1,
                onClick = { coroutineScope.launch { pagerState.animateScrollToPage(1) } }
            )
            Tab(
                text = { Text("Forex") },
                selected = pagerState.currentPage == 2,
                onClick = { coroutineScope.launch { pagerState.animateScrollToPage(2) } }
            )
        }
        HorizontalPager(state = pagerState) {
            when (it) {
                0 -> CalculatorScreen()
                1 -> ScalesScreen(navController)
                2 -> ForexScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    CalkTheme {
        TabbedScreen(rememberNavController())
    }
}

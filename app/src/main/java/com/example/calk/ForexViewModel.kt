package com.example.calk

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.text.DecimalFormat

@Serializable
data class ApiError(
    val info: String
)

@Serializable
data class ConversionResponse(
    val success: Boolean,
    val result: Double? = null,
    val error: ApiError? = null
)

class ForexViewModel : ViewModel() {

    var fromCurrency by mutableStateOf("USD")
    var toCurrency by mutableStateOf("EUR")
    var amount by mutableStateOf("1")
    var convertedAmount by mutableStateOf<String?>(null)
    var error by mutableStateOf<String?>(null)

    val currencies = listOf(
        "USD", "EUR", "GBP", "UGX", "KES", "TZS", "NGN", "GHS", "ZAR", "JPY", "CNY", "INR", "AUD", "CAD", "CHF"
    )

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }

    fun convert() {
        viewModelScope.launch {
            try {
                val apiKey = "8a3cc4ab13f6c508fa483c0200531f52"
                val url = "https://api.exchangerate.host/convert?from=$fromCurrency&to=$toCurrency&amount=${amount.toDoubleOrNull() ?: 0.0}&access_key=$apiKey"

                val response = client.get(url).body<ConversionResponse>()

                if (response.success && response.result != null) {
                    convertedAmount = DecimalFormat("#,##0.####").format(response.result)
                    error = null
                } else {
                    convertedAmount = null
                    error = response.error?.info ?: "Unknown API error"
                }
            } catch (e: Exception) {
                convertedAmount = null
                error = "Error: Could not fetch rates. Check your connection."
            }
        }
    }
}

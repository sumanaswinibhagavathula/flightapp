package com.example.flighttapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var showResult by remember { mutableStateOf(false) }
            var fromCity by remember { mutableStateOf("") }
            var toCity by remember { mutableStateOf("") }

            if (showResult) {
                ResultScreen(fromCity, toCity) {
                    showResult = false
                }
            } else {
                FlightScreen(
                    onSearchClick = { from, to ->
                        fromCity = from
                        toCity = to
                        showResult = true
                    }
                )
            }
        }
    }
}

@Composable
fun FlightScreen(onSearchClick: (String, String) -> Unit) {

    var fromCity by remember { mutableStateOf("") }
    var toCity by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "✈ Flight Booking App",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = fromCity,
                onValueChange = { fromCity = it },
                label = { Text("From City") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = toCity,
                onValueChange = { toCity = it },
                label = { Text("To City") }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { onSearchClick(fromCity, toCity) }) {
                Text("Search Flights")
            }
        }
    }
}

@Composable
fun ResultScreen(from: String, to: String, onBack: () -> Unit) {

    val flights = listOf(
        "IndiGo - 6:00 AM",
        "Air India - 9:30 AM",
        "Vistara - 1:15 PM",
        "SpiceJet - 6:45 PM"
    )

    Surface(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "✈ Flights from $from to $to",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(20.dp))

            flights.forEach { flight ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Text(
                        text = flight,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = onBack) {
                Text("Back")
            }
        }
    }
}
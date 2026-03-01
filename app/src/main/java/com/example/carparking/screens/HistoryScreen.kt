package com.example.carparking.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.navigation.NavController
import com.example.carparking.model.ParkingRecord
import com.example.carparking.network.ApiClient

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(navController: NavController) {

    var historyList by remember { mutableStateOf<List<ParkingRecord>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            historyList = ApiClient.parkingApi.getParkingHistory()
        } catch (e: Exception) {
            errorMessage = e.message ?: "An unknown error occurred."
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Parking History") }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator()
                }
                errorMessage != null -> {
                    Text(text = "Error: $errorMessage", color = MaterialTheme.colorScheme.error)
                }
                historyList.isEmpty() -> {
                    Text("No parking history available", style = MaterialTheme.typography.bodyLarge)
                }
                else -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f), // take remaining space but stay within screen
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(historyList) { record ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 4.dp),
                                    elevation = CardDefaults.cardElevation(4.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("Car: ${record.carNumber}", style = MaterialTheme.typography.bodyLarge)
                                        Text("Driver: ${record.driverName}", style = MaterialTheme.typography.bodyMedium)
                                        Text("Slot: ${record.slot.id}", style = MaterialTheme.typography.bodyMedium)
                                        Text("Entry: ${record.entryTime}", style = MaterialTheme. typography.bodySmall)
                                        Text("Exit: ${record.exitTime ?: "Still Parked"}", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        TextButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        ) {
                            Text("Back")
                        }
                    }
                }
            }
        }
    }
}
package com.example.carparking.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.carparking.components.FancyButton
import com.example.carparking.components.SlotCard
import com.example.carparking.model.ParkingSlot
import com.example.carparking.network.ApiClient

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {

    var slots by remember { mutableStateOf<List<ParkingSlot>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch slots on screen launch
    LaunchedEffect(Unit) {
        try {
            slots = ApiClient.parkingApi.getSlots()
        } catch (e: Exception) {
            // Handle error
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Parking Dashboard", style = MaterialTheme.typography.titleLarge) })
        }
    ) { padding ->

        Column(
            modifier = Modifier.padding(padding).padding(16.dp)
        ) {

            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.fillMaxWidth().padding(16.dp))
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.height(450.dp)
                ) {
                    items(slots.size) { index ->
                        val slot = slots[index]
                        SlotCard(slot.id, slot.status == "OCCUPIED")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            FancyButton("Park Car") { navController.navigate("entry") }
            Spacer(modifier = Modifier.height(12.dp))
            FancyButton("Exit Car") { navController.navigate("exit") }
            Spacer(modifier = Modifier.height(12.dp))
            FancyButton("View History") { navController.navigate("history") }
        }
    }
}
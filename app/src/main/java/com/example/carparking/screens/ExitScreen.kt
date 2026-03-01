package com.example.carparking.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.carparking.components.FancyButton
import com.example.carparking.model.ExitRequest
import com.example.carparking.network.ApiClient
import kotlinx.coroutines.launch
import retrofit2.HttpException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExitScreen(navController: NavController) {

    var carNumber by remember { mutableStateOf("") }
    var carNumberError by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(title = { Text("Vehicle Exit") })
        }
    ) { padding ->

        Card(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                OutlinedTextField(
                    value = carNumber,
                    onValueChange = { 
                        carNumber = it 
                        carNumberError = false
                    },
                    label = { Text("Car Number") },
                    isError = carNumberError,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
                if (carNumberError) {
                    Text(
                        text = "Car number is required",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                FancyButton("Exit Car") {
                    if (carNumber.isBlank()) {
                        carNumberError = true
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Please enter car number",
                                duration = SnackbarDuration.Short
                            )
                        }
                    } else {
                        scope.launch {
                            try {
                                val response = ApiClient.parkingApi.vehicleExit(
                                    ExitRequest(carNumber.trim())
                                )

                                snackbarHostState.showSnackbar(
                                    message = response,
                                    duration = SnackbarDuration.Short
                                )

                                carNumber = "" // clear field

                            } catch (e: HttpException) {
                                val errorBody = e.response()?.errorBody()?.string() ?: "Unknown error"
                                snackbarHostState.showSnackbar(
                                    message = errorBody,
                                    duration = SnackbarDuration.Long
                                )
                            } catch (e: Exception) {
                                snackbarHostState.showSnackbar(
                                    message = "Error: ${e.localizedMessage}",
                                    duration = SnackbarDuration.Short
                                )
                                e.printStackTrace()
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = { navController.popBackStack() },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Back")
                }
            }
        }
    }
}
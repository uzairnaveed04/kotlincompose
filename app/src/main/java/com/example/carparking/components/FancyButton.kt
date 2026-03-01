package com.example.carparking.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.carparking.ui.theme.PrimaryBlue

@Composable
fun FancyButton(text: String, onClick: () -> Unit) {

    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryBlue
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
    ) {
        Text(text, color = Color.White)
    }
}
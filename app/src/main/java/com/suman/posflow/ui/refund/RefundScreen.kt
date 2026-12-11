package com.suman.posflow.ui.refund

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RefundScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Refund",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("Enter Refund amount")

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}
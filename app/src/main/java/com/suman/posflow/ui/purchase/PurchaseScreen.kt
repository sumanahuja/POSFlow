package com.suman.posflow.ui.purchase

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PurchaseScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Purchase",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("Enter purchase amount")

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}
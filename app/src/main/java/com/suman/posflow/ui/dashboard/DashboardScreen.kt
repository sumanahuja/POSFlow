package com.suman.posflow.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable fun DashboardScreen () {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(text = "POS FLOW", style = MaterialTheme.typography.headlineLarge)
        Text(text = "TRANSACTION MANAGEMENT SYSTEM")
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp) ,
                verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Today's net sales")
                Text(
                    text = "$0.00",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text("0 transactions")
                DashBoardButton("Purchase") {}
                DashBoardButton("Refund") {}
                DashBoardButton("Trasaction History"){}
                DashBoardButton("Purchase"){}
                DashBoardButton("Purchase"){}
            }
        }
    }



}

@Composable
fun DashBoardButton(title: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(title)
    }
}
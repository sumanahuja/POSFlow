package com.suman.posflow.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.magnifier
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.suman.posflow.ui.theme.PosBackground
import com.suman.posflow.ui.theme.PosIconBackground
import com.suman.posflow.ui.theme.PosPrimary
import com.suman.posflow.ui.theme.PosSecondaryText

@Preview(showBackground = true, showSystemUi = true)
@Composable fun DashboardScreen ( modifier: Modifier = Modifier,
                                  onPurchaseClick: () -> Unit = {},
                                  onRefundClick: () -> Unit = {},
                                  onTransactionsClick: () -> Unit = {},
                                  onSettlementClick: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PosBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        DashboardHeader()
        SalesSummaryCard()

       /* Text(text = "POS FLOW", style = MaterialTheme.typography.headlineLarge)
        Text(text = "TRANSACTION MANAGEMENT SYSTEM")*/
        Text(
            text = "Quick actions",
            style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.SemiBold,
        color= PosPrimary
            )
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashBoardButton(
                title = "Purchase",
                icon = Icons.Default.CreditCard,
                modifier = Modifier.weight(1f),
                onClick = onPurchaseClick
            )
            DashBoardButton(
                title = "Refund",
                icon = Icons.Default.Undo,
                modifier = Modifier.weight(1f),
                onClick = onRefundClick
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashBoardButton(
                title = "Transactions" ,
                icon= Icons.Default.History,
                modifier = Modifier.weight(1f),
                onClick = onTransactionsClick
            )

            DashBoardButton(
                title = "Settlement",
                icon = Icons.Default.Calculate,
                modifier = Modifier.weight(1f),
                onClick =onSettlementClick
            )
        }
        Text(
            text = "POSFlow v0.1.0",
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            ),
            color = PosSecondaryText,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
        /*Card(modifier = Modifier.fillMaxWidth()) {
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
*/
        @Composable
        private fun SalesSummaryCard() {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = PosPrimary,
                    contentColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Today's net sales",
                        color = Color.White.copy(alpha = 0.8f)
                    )

                    Text(
                        text = "$0.00",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider(
                        color = Color.White.copy(alpha = 0.2f)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SalesSummaryItem(
                            title = "Purchases",
                            value = "0",
                            modifier = Modifier.weight(1f)
                        )

                        SalesSummaryItem(
                            title = "Refunds",
                            value = "0",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

@Composable
private fun SalesSummaryItem(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {

        Text(
            text = title,
            color = Color.White.copy(alpha = 0.8f),
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = value,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
private fun DashBoardButton(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = PosIconBackground,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PosPrimary,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                color = PosPrimary,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
        @Composable
        private fun DashboardHeader() {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "POSFlow",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = PosPrimary
                    )

                    Text(
                        text = "Merchant Dashboard",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PosSecondaryText
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = PosPrimary
                    )
                }
            }
        }

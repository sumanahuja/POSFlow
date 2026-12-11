package com.suman.posflow.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.suman.posflow.ui.dashboard.DashboardScreen
import com.suman.posflow.ui.purchase.PurchaseScreen
import com.suman.posflow.ui.refund.RefundScreen
import com.suman.posflow.ui.transactions.TransactionsScreen
import com.suman.posflow.ui.settlement.SettlementScreen

@Composable
fun POSFlowNavHost(
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()
    DisposableEffect(navController) {

        val listener = NavController.OnDestinationChangedListener {
                _, destination, _ ->

            Log.d(
                "POSFlowNavigation",
                "Current destination: ${destination.route}"
            )
        }

        navController.addOnDestinationChangedListener(listener)

        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route,
        modifier = modifier
    ) {

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onPurchaseClick = {
                    navController.navigate(Screen.Purchase.route){launchSingleTop=true}
                },
                onRefundClick = {
                    navController.navigate(Screen.Refund.route){launchSingleTop=true}
                },
                onTransactionsClick = {
                    navController.navigate(Screen.Transactions.route){launchSingleTop=true}
                },
                onSettlementClick = {
                    navController.navigate(Screen.Settlement.route){launchSingleTop=true}
                }
            )
        }

        composable(Screen.Purchase.route) {
            PurchaseScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Refund.route) {
            RefundScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Transactions.route) {
            TransactionsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Settlement.route) {
            SettlementScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
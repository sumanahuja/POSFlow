package com.suman.posflow.navigation

sealed class Screen(val route: String) {

    data object Dashboard : Screen("dashboard")

    data object Purchase : Screen("purchase")

    data object Refund : Screen("refund")

    data object Transactions : Screen("transactions")

    data object Settlement : Screen("settlement")
}
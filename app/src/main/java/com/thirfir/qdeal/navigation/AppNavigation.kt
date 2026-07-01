package com.thirfir.qdeal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.thirfir.qdeal.navigation.route.RootRoute

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(RootRoute.Deal)

    NavDisplay(
        backStack = backStack,
        onBack = backStack::removeLastOrNull,
        entryProvider = entryProvider {
            entry<RootRoute.Deal> {
                DealNavigation(
                    onExit = backStack::removeLastOrNull
                )
            }
        }
    )
}
package com.thirfir.qdeal.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.thirfir.feature.deal.main.screen.DealScreen
import com.thirfir.feature.deal.main.screen.DealsScreen
import com.thirfir.qdeal.navigation.route.DealRoute

@Composable
fun DealNavigation(
    onExit: () -> Unit
) {
    val dealBackStack = rememberNavBackStack(DealRoute.Deals)

    NavDisplay(
        backStack = dealBackStack,
        onBack = {
            if (dealBackStack.size > 1)
                dealBackStack.removeLastOrNull()
            else
                onExit()
        },
        entryProvider = entryProvider {
            entry<DealRoute.Deals> {
                DealsScreen(
                    modifier = Modifier.fillMaxSize(),
                    onNavigateToDealDetail = { deal ->
                        dealBackStack.add(DealRoute.Deal(deal))
                    }
                )
            }
            entry<DealRoute.Deal> {
                DealScreen(
                    modifier = Modifier.fillMaxSize(),
                    deal = it.deal,
                    onExternalBrowserOpened = {
                        dealBackStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}

package com.thirfir.feature.deal.main.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.thirfir.feature.deal.main.viewmodel.DealsUiState

@Composable
internal fun DealsScreenContent(
    state: DealsUiState,
    action: DealsScreenAction,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
    ) {
        when (state) {
            is DealsUiState.Success -> DealsScreenSuccessContent(
                state = state,
                onItemClick = action.onDealItemClick,
                modifier = Modifier
            )
            is DealsUiState.Loading -> DealsScreenLoadingContent(
                modifier = Modifier
            )
            is DealsUiState.LoadFailed -> DealsScreenLoadFailedContent(
                modifier = Modifier
            )
        }
    }
}
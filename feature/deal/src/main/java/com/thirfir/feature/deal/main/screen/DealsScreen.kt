package com.thirfir.feature.deal.main.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.thirfir.core.model.Deal
import com.thirfir.feature.deal.main.viewmodel.DealsSideEffect
import com.thirfir.feature.deal.main.viewmodel.DealsViewModel

@Composable
fun DealsScreen(
    modifier: Modifier = Modifier,
    onNavigateToDealDetail: (Deal) -> Unit,
    viewModel: DealsViewModel = hiltViewModel()
) {

    val state = viewModel.collectAsState()

    DealsScreenContent(
        state = state,
        action = DealsScreenAction(
            onRefresh = viewModel::refresh,
            onDealItemClick = viewModel::onDealItemClicked
        ),
        modifier = modifier
    )

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            is DealsSideEffect.OnRefresh -> viewModel.loadDeals()
            is DealsSideEffect.NavigateToDealDetail -> onNavigateToDealDetail(sideEffect.deal)
        }
    }
}

@Immutable
internal data class DealsScreenAction(
    val onRefresh: () -> Unit,
    val onDealItemClick: (Deal) -> Unit,
)

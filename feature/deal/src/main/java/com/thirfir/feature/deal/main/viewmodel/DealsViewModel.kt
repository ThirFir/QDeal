package com.thirfir.feature.deal.main.viewmodel

import androidx.lifecycle.viewModelScope
import com.thirfir.core.domain.usecase.GetDealsUseCase
import com.thirfir.core.model.Deal
import com.thirfir.core.ui.base.BaseViewModel
import com.thirfir.core.ui.base.SideEffect
import com.thirfir.core.ui.base.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DealsViewModel @Inject constructor(
    private val getDealsUseCase: GetDealsUseCase
) : BaseViewModel<DealsUiState, DealsSideEffect>() {

    override val initialState = DealsUiState.Loading

    override suspend fun initialize() {
        getDealsUseCase().onSuccess {
            reduce(DealsUiState.Success(it))
        }.onFailure {
            reduce(DealsUiState.LoadFailed)
        }
    }

    fun loadDeals(){
        viewModelScope.launch {
            runOn<DealsUiState.Success> {
                reduce(DealsUiState.Loading)
                getDealsUseCase().onSuccess { deals ->
                    reduce(copy(deals = deals))
                }.onFailure {
                    reduce(DealsUiState.LoadFailed)
                }
            }
        }
    }

    fun refresh() {
        postSideEffect(DealsSideEffect.OnRefresh)
    }

    fun onDealItemClicked(deal: Deal) {
        postSideEffect(DealsSideEffect.NavigateToDealDetail(deal))
    }
}

sealed interface DealsUiState : UiState {
    data class Success(val deals: List<Deal>) : DealsUiState
    data object Loading : DealsUiState
    data object LoadFailed : DealsUiState
}

sealed interface DealsSideEffect : SideEffect {
    data object OnRefresh : DealsSideEffect
    data class NavigateToDealDetail(val deal: Deal) : DealsSideEffect
}
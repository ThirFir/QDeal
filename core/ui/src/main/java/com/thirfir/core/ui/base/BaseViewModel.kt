package com.thirfir.core.ui.base

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<S: UiState, E: SideEffect> : ViewModel() {

    abstract val initialState: S

    abstract suspend fun initialize()
    val state: StateFlow<S>
        field = MutableStateFlow(initialState)

    init {
        viewModelScope.launch {
            initialize()
        }
    }

    private val sideEffect = MutableSharedFlow<E>(extraBufferCapacity = 1)

    @SuppressLint("ComposableNaming")
    @Composable
    fun collectSideEffect(action: (E) -> Unit) {
        LaunchedEffect(Unit) {
            sideEffect.collect { sideEffect ->
                action(sideEffect)
            }
        }
    }

    fun reduce(state: S) {
        this.state.value = state
    }

    inline fun <reified SC : S> runOn(action: SC.() -> Unit) {
        val currentState = state.value
        if (currentState is SC)
            currentState.action()
    }

    @Composable
    fun collectAsState(): S {
        return state.collectAsStateWithLifecycle().value
    }
}
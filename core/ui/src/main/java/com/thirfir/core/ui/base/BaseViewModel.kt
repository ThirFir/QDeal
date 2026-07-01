package com.thirfir.core.ui.base

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.onSubscription
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

abstract class BaseViewModel<S: UiState, E: SideEffect> : ViewModel() {

    abstract val initialState: S

    private val _state by lazy { MutableStateFlow(initialState) }
    val state: StateFlow<S> by lazy { _state.onSubscription { initialize() } }

    private val sideEffect = MutableSharedFlow<E>(extraBufferCapacity = 1)

    abstract suspend fun initialize()

    @SuppressLint("ComposableNaming")
    @Composable
    fun collectSideEffect(action: (E) -> Unit) {
        LaunchedEffect(Unit) {
            sideEffect.collect { sideEffect ->
                action(sideEffect)
            }
        }
    }

    protected fun postSideEffect(sideEffect: E) {
        this.sideEffect.tryEmit(sideEffect)
    }

    fun reduce(state: S) {
        _state.value = state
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
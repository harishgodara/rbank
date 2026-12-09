package com.rbank.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rbank.core.crash.CrashReporter
import com.rbank.core.crash.NoOpCrashReporter
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S : UiState, I : UiIntent, E : UiEffect>(
    private val crashReporter: CrashReporter = NoOpCrashReporter,
) : ViewModel() {

    protected abstract fun createInitialState(): S

    private val _uiState: MutableStateFlow<S> by lazy { MutableStateFlow(createInitialState()) }
    val uiState: StateFlow<S> by lazy { _uiState.asStateFlow() }

    protected val currentState: S get() = _uiState.value

    private val intents = MutableSharedFlow<I>(
        extraBufferCapacity = INTENT_BUFFER,
        onBufferOverflow = BufferOverflow.SUSPEND,
    )

    private val _effect = Channel<E>(capacity = Channel.BUFFERED)
    val effect: Flow<E> = _effect.receiveAsFlow()

    private val intentErrorHandler = CoroutineExceptionHandler { _, throwable ->
        onUnhandledIntentError(throwable)
    }

    init {
        viewModelScope.launch(intentErrorHandler) {
            intents.collect { intent ->
                runCatching { handleIntent(intent) }
                    .onFailure(::onUnhandledIntentError)
            }
        }
    }

    protected abstract suspend fun handleIntent(intent: I)

    fun onIntent(intent: I) {
        viewModelScope.launch { intents.emit(intent) }
    }

    protected fun setState(reducer: S.() -> S) {
        _uiState.update { it.reducer() }
    }

    protected fun sendEffect(builder: () -> E): Job = viewModelScope.launch {
        _effect.send(builder())
    }

    protected open fun onUnhandledIntentError(throwable: Throwable) {
        crashReporter.recordException(
            throwable = throwable,
            message = "Unhandled intent error in ${this::class.simpleName}",
        )
    }

    override fun onCleared() {
        _effect.close()
        super.onCleared()
    }

    private companion object {
        const val INTENT_BUFFER = 64
    }
}

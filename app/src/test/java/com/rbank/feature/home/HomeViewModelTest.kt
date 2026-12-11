package com.rbank.feature.home

import com.rbank.R
import com.rbank.core.crash.NoOpCrashReporter
import com.rbank.testing.FakeHomeRepository
import com.rbank.testing.MainDispatcherRule
import com.rbank.testing.sampleDashboard
import java.io.IOException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeHomeRepository()

    private fun createViewModel() = HomeViewModel(repository, NoOpCrashReporter)

    @Test
    fun `loads dashboard once on creation`() {
        val viewModel = createViewModel()

        val state = viewModel.uiState.value
        assertEquals(sampleDashboard, state.dashboard)
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
        assertEquals(1, repository.getDashboardCalls)
    }

    @Test
    fun `uses dashboard already loaded during splash without calling the api again`() = runTest {
        repository.getDashboard()

        val viewModel = createViewModel()

        assertEquals(sampleDashboard, viewModel.uiState.value.dashboard)
        assertFalse(viewModel.uiState.value.isLoading)
        assertEquals(1, repository.getDashboardCalls)
    }

    @Test
    fun `shows loading while request is in flight`() {
        repository.gate = CompletableDeferred()

        val viewModel = createViewModel()
        assertTrue(viewModel.uiState.value.isLoading)

        repository.gate?.complete(Unit)
        assertFalse(viewModel.uiState.value.isLoading)
        assertEquals(sampleDashboard, viewModel.uiState.value.dashboard)
    }

    @Test
    fun `maps failure to error message`() {
        repository.result = Result.failure(IOException())

        val viewModel = createViewModel()

        val state = viewModel.uiState.value
        assertEquals(R.string.error_no_internet, state.errorMessage)
        assertNull(state.dashboard)
        assertFalse(state.isLoading)
    }

    @Test
    fun `retry after failure clears error and loads dashboard`() {
        repository.result = Result.failure(IOException())
        val viewModel = createViewModel()

        repository.result = Result.success(sampleDashboard)
        viewModel.onIntent(HomeIntent.LoadDashboard)

        val state = viewModel.uiState.value
        assertNull(state.errorMessage)
        assertEquals(sampleDashboard, state.dashboard)
        assertEquals(2, repository.getDashboardCalls)
    }

    @Test
    fun `balance is hidden by default and toggles`() {
        val viewModel = createViewModel()
        assertFalse(viewModel.uiState.value.isBalanceVisible)

        viewModel.onIntent(HomeIntent.ToggleBalanceVisibility)
        assertTrue(viewModel.uiState.value.isBalanceVisible)

        viewModel.onIntent(HomeIntent.ToggleBalanceVisibility)
        assertFalse(viewModel.uiState.value.isBalanceVisible)
    }
}

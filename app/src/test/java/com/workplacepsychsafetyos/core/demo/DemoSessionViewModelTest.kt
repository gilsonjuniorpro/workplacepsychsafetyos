package com.workplacepsychsafetyos.core.demo

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.core.demo.fakes.FakeDemoSessionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DemoSessionViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_exposesActiveProfileFromSession() = runTest(dispatcher) {
        val repository = FakeDemoSessionRepository(initialProfile = DemoProfile.EMPLOYEE)
        val viewModel = DemoSessionViewModel(repository)
        val collector = backgroundScope.launch { viewModel.uiState.collect {} }

        advanceUntilIdle()

        assertThat(viewModel.uiState.value.isLoading).isFalse()
        assertThat(viewModel.uiState.value.activeProfile).isEqualTo(DemoProfile.EMPLOYEE)
        collector.cancel()
    }

    @Test
    fun clearProfile_removesActiveProfile() = runTest(dispatcher) {
        val repository = FakeDemoSessionRepository(initialProfile = DemoProfile.MANAGER)
        val viewModel = DemoSessionViewModel(repository)
        val collector = backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        viewModel.clearProfile()
        advanceUntilIdle()

        assertThat(repository.activeProfile.value).isNull()
        assertThat(viewModel.uiState.value.activeProfile).isNull()
        collector.cancel()
    }
}

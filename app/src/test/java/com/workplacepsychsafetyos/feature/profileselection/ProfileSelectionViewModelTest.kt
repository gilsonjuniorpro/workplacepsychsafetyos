package com.workplacepsychsafetyos.feature.profileselection

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.core.demo.fakes.FakeDemoSessionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileSelectionViewModelTest {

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
    fun init_exposesPersistedProfileWhenPresent() = runTest(dispatcher) {
        val repository = FakeDemoSessionRepository(initialProfile = DemoProfile.HR)
        val viewModel = ProfileSelectionViewModel(repository)

        advanceUntilIdle()

        assertThat(viewModel.uiState.value.isLoading).isFalse()
        assertThat(viewModel.uiState.value.selectedProfile).isEqualTo(DemoProfile.HR)
        assertThat(viewModel.uiState.value.availableProfiles)
            .containsExactlyElementsIn(DemoProfile.entries)
            .inOrder()
    }

    @Test
    fun onProfileSelected_updatesSessionAndUiState() = runTest(dispatcher) {
        val repository = FakeDemoSessionRepository()
        val viewModel = ProfileSelectionViewModel(repository)
        advanceUntilIdle()

        viewModel.onProfileSelected(DemoProfile.MANAGER)
        advanceUntilIdle()

        assertThat(repository.activeProfile.value).isEqualTo(DemoProfile.MANAGER)
        assertThat(viewModel.uiState.value.selectedProfile).isEqualTo(DemoProfile.MANAGER)
    }

    @Test
    fun onResetDemo_clearsSession() = runTest(dispatcher) {
        val repository = FakeDemoSessionRepository(initialProfile = DemoProfile.LEGAL)
        val viewModel = ProfileSelectionViewModel(repository)
        advanceUntilIdle()

        viewModel.onResetDemo()
        advanceUntilIdle()

        assertThat(repository.resetCalls).isEqualTo(1)
        assertThat(repository.activeProfile.value).isNull()
        assertThat(viewModel.uiState.value.selectedProfile).isNull()
    }
}

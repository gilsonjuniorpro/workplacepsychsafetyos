package com.workplacepsychsafetyos.feature.employee.pulse

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.navigation.PulseCheckInRoute
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmitResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import com.workplacepsychsafetyos.feature.employee.DEMO_EMPLOYEE_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PulseCheckInUiState(
    val campaignId: String,
    val scores: Map<PulseTopic, Int> = PulseTopic.entries.associateWith { 3 },
    val isSubmitting: Boolean = false,
    val submitted: Boolean = false,
    val errorMessageKey: String? = null,
)

@HiltViewModel
class PulseCheckInViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val demoSessionRepository: DemoSessionRepository,
    private val pulseRepository: PulseRepository,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<PulseCheckInRoute>()

    private val _uiState = MutableStateFlow(PulseCheckInUiState(campaignId = route.campaignId))
    val uiState: StateFlow<PulseCheckInUiState> = _uiState.asStateFlow()

    fun onScoreChanged(topic: PulseTopic, score: Int) {
        _uiState.update { state ->
            state.copy(scores = state.scores + (topic to score.coerceIn(1, 5)))
        }
    }

    fun onSubmit() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, errorMessageKey = null) }
            val binding = demoSessionRepository.orgBinding.first()
            val draft = PulseSubmissionDraft(
                tenantId = binding.tenantId,
                teamId = binding.teamId,
                campaignId = route.campaignId,
                employeeId = DEMO_EMPLOYEE_ID,
                mode = PulseMode.ANONYMOUS,
                scores = _uiState.value.scores.mapValues { (_, score) -> LikertScore(score) },
                freeText = null,
            )
            when (val result = pulseRepository.submitPulse(draft)) {
                is PulseSubmitResult.Success,
                is PulseSubmitResult.AlreadySubmitted,
                -> _uiState.update { it.copy(isSubmitting = false, submitted = true) }

                PulseSubmitResult.CampaignClosed ->
                    _uiState.update {
                        it.copy(isSubmitting = false, errorMessageKey = "closed")
                    }

                PulseSubmitResult.CampaignNotFound ->
                    _uiState.update {
                        it.copy(isSubmitting = false, errorMessageKey = "missing")
                    }
            }
        }
    }
}

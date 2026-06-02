package com.workplacepsychsafetyos.feature.employee.pulse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic

@Composable
fun PulseCheckInRoute(
    onFinished: () -> Unit,
    onBack: () -> Unit,
    viewModel: PulseCheckInViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState.submitted) {
        if (uiState.submitted) onFinished()
    }
    PulseCheckInScreen(
        uiState = uiState,
        onScoreChanged = viewModel::onScoreChanged,
        onSubmit = viewModel::onSubmit,
        onBack = onBack,
    )
}

@Composable
fun PulseCheckInScreen(
    uiState: PulseCheckInUiState,
    onScoreChanged: (PulseTopic, Int) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.pulse_checkin_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = stringResource(R.string.pulse_checkin_anonymous_supporting),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        PulseTopic.entries.forEach { topic ->
            val label = stringResource(topic.labelRes())
            val score = uiState.scores.getValue(topic)
            Text(
                text = stringResource(R.string.pulse_topic_score_label, label, score),
                style = MaterialTheme.typography.bodyLarge,
            )
            Slider(
                value = score.toFloat(),
                onValueChange = { onScoreChanged(topic, it.toInt()) },
                valueRange = 1f..5f,
                steps = 3,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = label },
            )
        }

        uiState.errorMessageKey?.let { key ->
            val message = when (key) {
                "closed" -> stringResource(R.string.pulse_submit_error_closed)
                else -> stringResource(R.string.pulse_submit_error_missing)
            }
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge,
            )
        }

        val submitLabel = stringResource(R.string.action_submit_anonymous_pulse)
        Button(
            onClick = onSubmit,
            enabled = !uiState.isSubmitting,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = submitLabel },
        ) {
            Text(text = submitLabel)
        }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(R.string.action_back))
        }
    }
}

private fun PulseTopic.labelRes(): Int = when (this) {
    PulseTopic.INCLUSION -> R.string.pulse_topic_inclusion
    PulseTopic.SPEAK_UP_SAFETY -> R.string.pulse_topic_speak_up
    PulseTopic.WORKLOAD_BURNOUT -> R.string.pulse_topic_burnout
    PulseTopic.MANAGER_SUPPORT -> R.string.pulse_topic_manager_support
    PulseTopic.HARASSMENT_CLIMATE -> R.string.pulse_topic_harassment
    PulseTopic.RETALIATION_FEAR -> R.string.pulse_topic_retaliation
}

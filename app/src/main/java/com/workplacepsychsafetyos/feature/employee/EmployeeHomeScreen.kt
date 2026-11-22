package com.workplacepsychsafetyos.feature.employee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R

@Composable
fun EmployeeHomeRoute(
    onSwitchProfile: () -> Unit,
    onStartPulse: (campaignId: String) -> Unit = {},
    onOpenHistory: () -> Unit = {},
    onRaiseConcern: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: EmployeeHomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    EmployeeHomeScreen(
        uiState = uiState,
        onSwitchProfile = onSwitchProfile,
        onStartPulse = onStartPulse,
        onOpenHistory = onOpenHistory,
        onRaiseConcern = onRaiseConcern,
        modifier = modifier,
    )
}

@Composable
fun EmployeeHomeScreen(
    uiState: EmployeeHomeUiState,
    onSwitchProfile: () -> Unit,
    onStartPulse: (campaignId: String) -> Unit,
    onOpenHistory: () -> Unit,
    onRaiseConcern: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val switchLabel = stringResource(R.string.action_switch_demo_profile)
    val historyLabel = stringResource(R.string.action_open_pulse_history)
    val concernLabel = stringResource(R.string.action_raise_concern)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.employee_hub_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = stringResource(R.string.employee_home_supporting),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        when {
            uiState.isLoading -> {
                val loadingDescription = stringResource(R.string.employee_pulse_due_loading)
                CircularProgressIndicator(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .semantics { contentDescription = loadingDescription },
                )
            }

            uiState.pulseDue == null -> {
                Text(
                    text = stringResource(R.string.employee_pulse_due_empty),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            uiState.pulseDue.alreadySubmitted -> {
                Text(
                    text = stringResource(
                        R.string.employee_pulse_due_submitted,
                        uiState.pulseDue.campaign.title,
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }

            else -> {
                val campaign = uiState.pulseDue.campaign
                Text(
                    text = stringResource(R.string.employee_pulse_due_title),
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    text = stringResource(
                        R.string.employee_pulse_due_body,
                        campaign.title,
                        campaign.dueLabel,
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                val startLabel = stringResource(R.string.action_start_pulse)
                Button(
                    onClick = { onStartPulse(campaign.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { contentDescription = startLabel },
                ) {
                    Text(text = startLabel)
                }
            }
        }

        OutlinedButton(
            onClick = onRaiseConcern,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = concernLabel },
        ) {
            Text(text = concernLabel)
        }
        OutlinedButton(
            onClick = onOpenHistory,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = historyLabel },
        ) {
            Text(text = historyLabel)
        }
        OutlinedButton(
            onClick = onSwitchProfile,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = switchLabel },
        ) {
            Text(text = switchLabel)
        }
    }
}

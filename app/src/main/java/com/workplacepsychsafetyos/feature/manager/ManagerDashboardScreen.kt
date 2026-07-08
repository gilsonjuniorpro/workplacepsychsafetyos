package com.workplacepsychsafetyos.feature.manager

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationResult

@Composable
fun ManagerDashboardRoute(
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ManagerDashboardViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ManagerDashboardScreen(uiState = uiState, onSwitchProfile = onSwitchProfile, modifier = modifier)
}

@Composable
fun ManagerDashboardScreen(
    uiState: ManagerDashboardUiState,
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp, 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.manager_hub_title), style = MaterialTheme.typography.headlineMedium)
        Text(
            stringResource(R.string.manager_dashboard_supporting),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (uiState.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
        } else {
            when (val agg = uiState.aggregation) {
                is AggregationResult.BelowThreshold -> Text(
                    stringResource(R.string.manager_aggregation_below_k, agg.responseCount, agg.thresholdK),
                )
                is AggregationResult.Ready -> Text(
                    stringResource(
                        R.string.manager_aggregation_ready,
                        agg.aggregation.responseCount,
                        String.format("%.1f", agg.aggregation.averageScores.values.average()),
                    ),
                )
                null -> Text(stringResource(R.string.manager_aggregation_empty))
            }
            if (uiState.signals.isEmpty()) {
                Text(stringResource(R.string.manager_signals_empty))
            } else {
                uiState.signals.forEach { signal ->
                    Text(
                        stringResource(
                            R.string.manager_signal_row,
                            signal.type.name,
                            signal.severity.name,
                            signal.summary,
                        ),
                    )
                }
            }
        }
        OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_switch_demo_profile))
        }
    }
}

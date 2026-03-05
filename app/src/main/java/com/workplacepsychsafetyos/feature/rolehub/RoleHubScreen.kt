package com.workplacepsychsafetyos.feature.rolehub

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.workplacepsychsafetyos.R
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile

@Composable
fun RoleHubRoute(
    profile: DemoProfile,
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val title = stringResource(profile.hubTitleRes())
    val supporting = stringResource(profile.hubSupportingRes())
    val switchLabel = stringResource(R.string.action_switch_demo_profile)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = supporting,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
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

private fun DemoProfile.hubTitleRes(): Int = when (this) {
    DemoProfile.EMPLOYEE -> R.string.employee_hub_title
    DemoProfile.MANAGER -> R.string.manager_hub_title
    DemoProfile.HR -> R.string.hr_hub_title
    DemoProfile.LEGAL -> R.string.legal_hub_title
}

private fun DemoProfile.hubSupportingRes(): Int = when (this) {
    DemoProfile.EMPLOYEE -> R.string.employee_hub_supporting
    DemoProfile.MANAGER -> R.string.manager_hub_supporting
    DemoProfile.HR -> R.string.hr_hub_supporting
    DemoProfile.LEGAL -> R.string.legal_hub_supporting
}

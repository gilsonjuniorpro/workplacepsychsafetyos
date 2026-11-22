package com.workplacepsychsafetyos.core.navigation

import androidx.navigation.NavController
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import kotlinx.serialization.Serializable

@Serializable
data object ProfileSelectionRoute

@Serializable
data object EmployeeHubRoute

@Serializable
data object ManagerHubRoute

@Serializable
data object HrHubRoute

@Serializable
data object LegalHubRoute

@Serializable
data class PulseCheckInRoute(val campaignId: String)

@Serializable
data object PulseHistoryRoute

@Serializable
data class HrCaseDetailRoute(val caseId: String)

fun NavController.navigateToProfileHub(profile: DemoProfile) {
    when (profile) {
        DemoProfile.EMPLOYEE -> navigate(EmployeeHubRoute) { launchSingleTop = true }
        DemoProfile.MANAGER -> navigate(ManagerHubRoute) { launchSingleTop = true }
        DemoProfile.HR -> navigate(HrHubRoute) { launchSingleTop = true }
        DemoProfile.LEGAL -> navigate(LegalHubRoute) { launchSingleTop = true }
    }
}

@Serializable
data object RaiseConcernRoute

@Serializable
data object AboutRoute

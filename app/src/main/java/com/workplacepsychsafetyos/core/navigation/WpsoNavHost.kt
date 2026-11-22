package com.workplacepsychsafetyos.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.workplacepsychsafetyos.core.demo.DemoSessionViewModel
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.feature.about.AboutRoute as AboutScreen
import com.workplacepsychsafetyos.feature.employee.EmployeeHomeRoute
import com.workplacepsychsafetyos.feature.employee.concern.RaiseConcernRoute as RaiseConcernScreen
import com.workplacepsychsafetyos.feature.employee.history.PulseHistoryRoute as PulseHistoryScreen
import com.workplacepsychsafetyos.feature.employee.pulse.PulseCheckInRoute as PulseCheckInScreen
import com.workplacepsychsafetyos.feature.profileselection.ProfileSelectionRoute
import com.workplacepsychsafetyos.feature.hr.HrCaseDetailRoute as HrCaseDetailScreen
import com.workplacepsychsafetyos.feature.hr.HrCaseInboxRoute
import com.workplacepsychsafetyos.feature.legal.LegalQueueRoute
import com.workplacepsychsafetyos.feature.manager.ManagerDashboardRoute
import com.workplacepsychsafetyos.feature.rolehub.RoleHubRoute

@Composable
fun WpsoNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionViewModel: DemoSessionViewModel = hiltViewModel(),
) {
    val sessionState by sessionViewModel.uiState.collectAsStateWithLifecycle()
    var didRestoreNavigation by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(sessionState.isLoading, sessionState.activeProfile, didRestoreNavigation) {
        if (sessionState.isLoading || didRestoreNavigation) return@LaunchedEffect
        val profile = sessionState.activeProfile ?: return@LaunchedEffect
        navController.navigateToProfileHub(profile)
        didRestoreNavigation = true
    }

    fun navigateToProfile(profile: DemoProfile) {
        didRestoreNavigation = true
        navController.navigateToProfileHub(profile)
    }

    fun switchProfile() {
        sessionViewModel.clearProfile()
        didRestoreNavigation = true
        navController.navigate(ProfileSelectionRoute) {
            popUpTo(ProfileSelectionRoute) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = ProfileSelectionRoute,
        modifier = modifier,
    ) {
        composable<AboutRoute> {
            AboutScreen(onBack = { navController.popBackStack() })
        }
        composable<ProfileSelectionRoute> {
            ProfileSelectionRoute(
                onProfileChosen = ::navigateToProfile,
                onOpenAbout = { navController.navigate(AboutRoute) },
            )
        }
        composable<EmployeeHubRoute> {
            EmployeeHomeRoute(
                onSwitchProfile = ::switchProfile,
                onStartPulse = { campaignId ->
                    navController.navigate(PulseCheckInRoute(campaignId))
                },
                onOpenHistory = {
                    navController.navigate(PulseHistoryRoute)
                },
                onRaiseConcern = {
                    navController.navigate(RaiseConcernRoute)
                },
            )
        }
        composable<PulseCheckInRoute> {
            PulseCheckInScreen(
                onFinished = {
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                },
            )
        }
        composable<RaiseConcernRoute> {
            RaiseConcernScreen(
                onFinished = { navController.popBackStack() },
                onBack = { navController.popBackStack() },
            )
        }
        composable<PulseHistoryRoute> {
            PulseHistoryScreen(
                onBack = { navController.popBackStack() },
            )
        }
        composable<ManagerHubRoute> {
            ManagerDashboardRoute(onSwitchProfile = ::switchProfile)
        }
        composable<HrCaseDetailRoute> {
            HrCaseDetailScreen(onBack = { navController.popBackStack() })
        }
        composable<HrHubRoute> {
            HrCaseInboxRoute(
                onSwitchProfile = ::switchProfile,
                onOpenCase = { caseId -> navController.navigate(HrCaseDetailRoute(caseId)) },
            )
        }
        composable<LegalHubRoute> {
            LegalQueueRoute(onSwitchProfile = ::switchProfile)
        }
    }
}

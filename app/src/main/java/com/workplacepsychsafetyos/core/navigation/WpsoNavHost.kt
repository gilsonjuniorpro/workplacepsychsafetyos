package com.workplacepsychsafetyos.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.workplacepsychsafetyos.feature.shell.ShellHomeRoute as ShellHomeScreen

@Composable
fun WpsoNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = ShellHomeRoute,
        modifier = modifier,
    ) {
        composable<ShellHomeRoute> {
            ShellHomeScreen()
        }
    }
}

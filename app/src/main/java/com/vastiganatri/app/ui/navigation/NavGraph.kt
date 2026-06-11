package com.vastiganatri.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.vastiganatri.app.ui.screens.auth.LoginScreen
import com.vastiganatri.app.ui.screens.dashboard.DashboardScreen
import com.vastiganatri.app.ui.screens.family.FamilyFormScreen
import com.vastiganatri.app.ui.screens.family.FamilyListScreen
import com.vastiganatri.app.ui.screens.member.MemberFormScreen
import com.vastiganatri.app.ui.screens.member.MemberListScreen
import com.vastiganatri.app.ui.screens.plot.PlotDetailScreen
import com.vastiganatri.app.ui.screens.plot.PlotFormScreen
import com.vastiganatri.app.ui.screens.plot.PlotListScreen
import com.vastiganatri.app.ui.screens.reports.ReportsScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(DashboardRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<DashboardRoute> {
            DashboardScreen(
                onNavigateToPlots = { navController.navigate(PlotListRoute) },
                onNavigateToReports = { navController.navigate(ReportsRoute) },
                onLogout = {
                    navController.navigate(LoginRoute) {
                        popUpTo(DashboardRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<PlotListRoute> {
            PlotListScreen(
                onNavigateToPlotDetail = { plotId -> navController.navigate(PlotDetailRoute(plotId)) },
                onNavigateToAddPlot = { navController.navigate(PlotFormRoute()) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<PlotDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<PlotDetailRoute>()
            PlotDetailScreen(
                plotId = route.plotId,
                onNavigateToEditPlot = { navController.navigate(PlotFormRoute(route.plotId)) },
                onNavigateToFamilyList = { navController.navigate(FamilyListRoute(route.plotId)) },
                onNavigateToAddFamily = { navController.navigate(FamilyFormRoute(route.plotId)) },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<PlotFormRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<PlotFormRoute>()
            PlotFormScreen(
                plotId = route.plotId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<FamilyListRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<FamilyListRoute>()
            FamilyListScreen(
                plotId = route.plotId,
                onNavigateToFamilyForm = { familyId ->
                    navController.navigate(FamilyFormRoute(route.plotId, familyId))
                },
                onNavigateToAddFamily = {
                    navController.navigate(FamilyFormRoute(route.plotId))
                },
                onNavigateToMembers = { familyId ->
                    navController.navigate(MemberListRoute(familyId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<FamilyFormRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<FamilyFormRoute>()
            FamilyFormScreen(
                plotId = route.plotId,
                familyId = route.familyId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<MemberListRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<MemberListRoute>()
            MemberListScreen(
                familyId = route.familyId,
                onNavigateToAddMember = {
                    navController.navigate(MemberFormRoute(route.familyId))
                },
                onNavigateToEditMember = { memberId ->
                    navController.navigate(MemberFormRoute(route.familyId, memberId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<MemberFormRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<MemberFormRoute>()
            MemberFormScreen(
                familyId = route.familyId,
                memberId = route.memberId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<ReportsRoute> {
            ReportsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

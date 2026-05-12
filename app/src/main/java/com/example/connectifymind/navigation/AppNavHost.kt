package com.example.connectifymind.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.connectifymind.ui.theme.screens.admin.AdminDashboard
import com.example.connectifymind.ui.theme.screens.adminapproval.AdminApprovalScreen
import com.example.connectifymind.ui.theme.screens.chat.ChatScreen
import com.example.connectifymind.ui.theme.screens.createevent.CreateEventScreen
import com.example.connectifymind.ui.theme.screens.Discovery.DiscoveryScreen
import com.example.connectifymind.ui.theme.screens.Events.EventDetailsScreen
import com.example.connectifymind.ui.theme.screens.home.HomeScreen
import com.example.connectifymind.ui.theme.screens.InterestSelection.InterestSelectionScreen
import com.example.connectifymind.ui.theme.screens.Leaderboard.LeaderboardScreen
import com.example.connectifymind.ui.theme.screens.login.LoginScreen
import com.example.connectifymind.ui.theme.screens.Notification.NotificationScreen
import com.example.connectifymind.ui.theme.screens.Organiser.OrganiserDashboardScreen
import com.example.connectifymind.ui.theme.screens.signup.SignupScreen
import com.example.connectifymind.ui.theme.screens.splash.SplashScreen
import com.example.connectifymind.ui.theme.screens.user.ProfileScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination,
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController = navController)
        }
        composable(ROUTE_SIGNUP) {
            SignupScreen(navController = navController)
        }
        composable(ROUTE_INTERESTSELECTION) {
            InterestSelectionScreen(navController = navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController = navController)
        }
        composable(ROUTE_DISCOVERY) {
            DiscoveryScreen(navController = navController)
        }
        composable(ROUTE_EVENT_DETAILS) {
            EventDetailsScreen(navController = navController)
        }
        composable(ROUTE_CREATE_EVENT) {
            CreateEventScreen(navController = navController)
        }
        composable(ROUTE_PROFILE) {
            ProfileScreen(navController = navController)
        }
        composable(ROUTE_NOTIFICATIONS) {
            NotificationScreen(navController = navController)
        }
        composable(ROUTE_CHAT) {
            ChatScreen(navController = navController)
        }
        composable(ROUTE_LEADERBOARD) {
            LeaderboardScreen(navController = navController)
        }
        composable(ROUTE_ADMIN_APPROVAL) {
            AdminApprovalScreen(navController = navController)
        }
        composable(ROUTE_ADMIN_DASHBOARD) {
            AdminDashboard(navController = navController)
        }
        composable(ROUTE_ORGANISER_DASHBOARD) {
            OrganiserDashboardScreen(navController = navController)
        }
    }
}

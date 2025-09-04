package com.met.peered.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.met.peered.ui.screens.LoginScreen
import com.met.peered.ui.theme.screens.home.HomeScreen
import com.met.peered.ui.theme.screens.register.RegisterScreen
import com.met.peered.ui.theme.screens.sessions.AddSessionScreen
import com.met.peered.ui.theme.screens.sessions.BookSessionScreen
import com.met.peered.ui.theme.screens.sessions.ListSessionScreen
import com.met.peered.ui.theme.screens.sessions.UpdateSessionScreen
import com.met.peered.ui.theme.screens.splash.SplashScreen
import com.met.peered.ui.theme.screens.student.StudentDashboard
import com.met.peered.ui.theme.screens.student.StudentProfileScreen
import com.met.peered.ui.theme.screens.student.StudentTutorsScreen
import com.met.peered.ui.theme.screens.tutor.TutorDashboard
import com.met.peered.ui.theme.screens.tutor.TutorProfileScreen
import com.met.peered.viewmodel.AuthViewModel
import com.met.peered.viewmodel.SessionViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH

) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // Authentication Routes
        composable(ROUTE_SPLASH) { SplashScreen(navController) }
        composable(ROUTE_HOME) { HomeScreen(navController) }
        composable(ROUTE_LOGIN) { LoginScreen(navController) }
        composable(ROUTE_REGISTER) { RegisterScreen(navController) }

        // Dashboard Routes
        composable(ROUTE_STUDENT) { StudentDashboard(navController) }
        composable(ROUTE_TUTOR) { TutorDashboard(navController) }

        // Profile Routes
        composable(ROUTE_STUDENT_PROFILE) {
            val authViewModel: AuthViewModel=viewModel()
            StudentProfileScreen(navController,authViewModel) }
        composable(ROUTE_TUTOR_PROFILE) {
            val authViewModel: AuthViewModel=viewModel()
            TutorProfileScreen(navController,) }
        composable(ROUTE_STUDENT_TUTOR) { StudentTutorsScreen(navController) }

        // Session Routes
        composable(
            route = "$ROUTE_ADD_SESSION/{tutorId}/{studentId}",
            arguments = listOf(
                navArgument("tutorId") { type = NavType.StringType },
                navArgument("studentId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val tutorId = backStackEntry.arguments?.getString("tutorId") ?: ""
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            val sessionViewModel: SessionViewModel = viewModel()

            AddSessionScreen(
                navController = navController,
                tutorId = tutorId,
                studentId = studentId,
                sessionViewModel=sessionViewModel
            )
        }

        composable(
            route = "$ROUTE_BOOK_SESSION/{studentId}",
            arguments = listOf(navArgument("studentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sessionViewModel: SessionViewModel = viewModel()
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            BookSessionScreen(navController, sessionViewModel, studentId)
        }

        composable(
            route = "$ROUTE_LIST_SESSION/{tutorId}",
            arguments = listOf(navArgument("tutorId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sessionViewModel: SessionViewModel = viewModel()
            val tutorId = backStackEntry.arguments?.getString("tutorId") ?: ""
            ListSessionScreen(navController, sessionViewModel, tutorId)
        }

        composable(
            route = "$ROUTE_UPDATE_SESSION/{sessionId}",
            arguments = listOf(navArgument("sessionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sessionViewModel: SessionViewModel = viewModel()
            val sessionId = backStackEntry.arguments?.getString("sessionId") ?: ""
            UpdateSessionScreen(
                navController = navController,
                sessionViewModel = sessionViewModel,
                sessionId = sessionId
            )
        }
    }
}

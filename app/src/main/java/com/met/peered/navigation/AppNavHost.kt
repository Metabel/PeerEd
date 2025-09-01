package com.met.peered.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.met.peered.ui.theme.screens.home.HomeScreen
import com.met.peered.ui.theme.screens.register.RegisterScreen
import com.met.peered.ui.theme.screens.splash.SplashScreen
import com.met.peered.ui.screens.LoginScreen
import com.met.peered.ui.screens.TutorDashboard
import com.met.peered.ui.theme.screens.sessions.AddSessionScreen
import com.met.peered.ui.theme.screens.sessions.BookSessionScreen
import com.met.peered.ui.theme.screens.student.StudentDashboard
import com.met.peered.ui.theme.screens.student.StudentProfileScreen
import com.met.peered.ui.theme.screens.student.StudentTutorsScreen
import com.met.peered.ui.theme.screens.tutor.TutorProfileScreen
import com.met.peered.ui.theme.screens.tutor.TutorSessionsScreen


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
        composable(ROUTE_SPLASH) { SplashScreen(navController) }
        composable(ROUTE_HOME) { HomeScreen(navController) }
        composable(ROUTE_LOGIN) { LoginScreen(navController) }
        composable(ROUTE_REGISTER) { RegisterScreen(navController) }
        composable(ROUTE_STUDENT){ StudentDashboard(navController) }
        composable(ROUTE_TUTOR){ TutorDashboard(navController) }
        composable(ROUTE_STUDENT_PROFILE){ StudentProfileScreen (navController)}
        composable(ROUTE_TUTOR_PROFILE){ TutorProfileScreen(navController) }
        composable(ROUTE_TUTOR_SESSION){ TutorSessionsScreen(navController) }
        composable(ROUTE_STUDENT_TUTOR){ StudentTutorsScreen(navController) }
        composable(ROUTE_ADD_SESSION){ AddSessionScreen(navController) }
        composable(ROUTE_BOOK_SESSION){ BookSessionScreen(navController) }






    }
}

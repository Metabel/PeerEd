package com.met.peered.ui.theme.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.R
import com.met.peered.navigation.ROUTE_LOGIN
import com.met.peered.navigation.ROUTE_REGISTER
import com.met.peered.navigation.ROUTE_SPLASH
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    // We use a separate Animatable to control the alpha (transparency) of the content for a fade-in effect.
    val alpha = remember { Animatable(0f) }

    // This coroutine runs once to perform the animation and navigation logic.
    LaunchedEffect(key1 = true) {
        // Fade in the content over 1000ms.
        alpha.animateTo(1f, animationSpec = tween(1000))

        // Wait for an additional 1000ms after the fade-in is complete.
        delay(1000)

        // Navigate to the register screen and pop the splash screen from the back stack.
        navController.navigate(ROUTE_REGISTER) {
            popUpTo(ROUTE_SPLASH) { inclusive = true }
        }
    }

    // The Box and Column layout remains the same for content placement.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD)), // A more vibrant and a consistent light blue background.
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "PeerEd logo",
                modifier = Modifier
                    .size(200.dp) // Increase logo size for better visibility.
                    .alpha(alpha.value) // Apply the fade-in animation.
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Welcome to PeerEd",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0), // Use a deep blue for a bold, consistent theme.
                modifier = Modifier.alpha(alpha.value) // Apply the fade-in animation to the text as well.
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Connecting students and tutors",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF6A6A6A), // A soft gray for a tagline
                modifier = Modifier.alpha(alpha.value) // Apply the fade-in animation.
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(rememberNavController())
}
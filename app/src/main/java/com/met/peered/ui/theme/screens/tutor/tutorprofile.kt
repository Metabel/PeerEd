package com.met.peered.ui.theme.screens.tutor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.viewmodel.AuthViewModel
import io.github.jan.supabase.gotrue.auth

@Composable
fun TutorProfileScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {
    var tutorProfile by remember { mutableStateOf<com.met.peered.models.UserProfile?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch logged-in tutor's details
    LaunchedEffect(Unit) {
        val email = authViewModel.supabase.auth.currentUserOrNull()?.email
        if (email != null) {
            authViewModel.fetchUserProfile(email) { profile ->
                tutorProfile = profile
                isLoading = false
            }
        } else {
            isLoading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF1565C0), Color(0xFFBBDEFB)) // Blue gradient like dashboard
                )
            )
    ) {
        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White)
                }
            }
            tutorProfile == null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Profile not found", color = Color.White)
                }
            }
            else -> {
                val tutor = tutorProfile!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Tutor Name and Role
                    Text(
                        text = tutor.fullname,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "Tutor",
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Profile Details Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(6.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            ProfileDetailItem(
                                icon = Icons.Default.Person,
                                label = "Full Name",
                                value = tutor.fullname
                            )
                            Divider(modifier = Modifier.padding(vertical = 8.dp))
                            ProfileDetailItem(
                                icon = Icons.Default.Email,
                                label = "Email",
                                value = tutor.email
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Back Button Only
                    Button(
                        onClick = { navController.popBackStack() },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                    ) {
                        Text("Back", color = Color(0xFF1565C0))
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileDetailItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF1565C0),
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, fontSize = 14.sp, color = Color.Gray)
            Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TutorProfilePreview() {
    TutorProfileScreen(rememberNavController())
}

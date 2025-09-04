package com.met.peered.ui.theme.screens.student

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
fun StudentProfileScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    var studentProfile by remember { mutableStateOf<com.met.peered.models.UserProfile?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch logged-in student's details
    LaunchedEffect(Unit) {
        val email = authViewModel.supabase.auth.currentUserOrNull()?.email
        if (email != null) {
            authViewModel.fetchUserProfile(email) { profile ->
                studentProfile = profile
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
                    listOf(Color(0xFF2E7D32), Color(0xFFA5D6A7)) // green gradient to match dashboard
                )
            )
    ) {
        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White)
                }
            }
            studentProfile == null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Profile not found", color = Color.White)
                }
            }
            else -> {
                val student = studentProfile!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Student Name and Role
                    Text(
                        text = student.fullname,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "Student",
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
                                value = student.fullname
                            )
                            Divider(modifier = Modifier.padding(vertical = 8.dp))
                            ProfileDetailItem(
                                icon = Icons.Default.Email,
                                label = "Email",
                                value = student.email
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
                        Text("Back", color = Color(0xFF2E7D32))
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
            tint = Color(0xFF2E7D32),
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, fontSize = 14.sp, color = Color.Gray)
            Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun StudentProfilePreview() {
//    StudentProfileScreen(rememberNavController())
//}

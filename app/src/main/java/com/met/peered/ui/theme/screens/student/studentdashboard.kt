package com.met.peered.ui.theme.screens.student

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.R
import com.met.peered.navigation.ROUTE_STUDENT
import com.met.peered.navigation.ROUTE_STUDENT_PROFILE
import com.met.peered.navigation.ROUTE_STUDENT_TUTOR
import com.met.peered.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentDashboard(navController: NavHostController) {
    val navItems = listOf("Home", "Tutors", "Profile")
    val navIcons = listOf(Icons.Default.Home, Icons.Default.List, Icons.Default.Person)
    val navRoutes = listOf(ROUTE_STUDENT, ROUTE_STUDENT_TUTOR, ROUTE_STUDENT_PROFILE)
    var selectedIndex by remember { mutableStateOf(0) }
    val authViewModel = AuthViewModel(navController, LocalContext.current)
    var showLogoutDialog by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                contentColor = Color(0xFF2E7D32)
            ) {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(navIcons[index], contentDescription = item) },
                        label = { Text(item) },
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                            navController.navigate(navRoutes[index]) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF2E7D32),
                            selectedTextColor = Color(0xFF2E7D32),
                            unselectedIconColor = Color(0xFF808080),
                            unselectedTextColor = Color(0xFF808080),
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF9FFF5))
                .padding(16.dp)
        ) {
            Text(
                "Hello, Student!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                "Your dashboard at a glance.",
//                fontSize = 16.sp,
//                color = Color(0xFF6A7383)
//            )
            Spacer(modifier = Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Available Tutors",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        color = Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Ready to find your perfect tutor? Browse and book sessions easily.",
                        color = Color(0xFF6A7383)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate(ROUTE_STUDENT_TUTOR) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Find Tutors", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Upcoming Sessions",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color(0xFF2E7D32)
            )
            Spacer(modifier = Modifier.height(12.dp))

            val sessions = listOf("Math - Tomorrow 10AM", "English - Friday 2PM", "Science - Monday 11AM")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(sessions) { session ->
                    Card(
                        modifier = Modifier.width(160.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.tutor),
                                contentDescription = "Tutor",
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(session.split(" - ")[0], fontWeight = FontWeight.Medium)
                            Text(session.split(" - ")[1], fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout") },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    authViewModel.logout()
                }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("No")
                }
            }
        )
    }
}
@Preview(showBackground = true)
@Composable
fun StudentDashboardPreview() {
    StudentDashboard(navController = rememberNavController())
}

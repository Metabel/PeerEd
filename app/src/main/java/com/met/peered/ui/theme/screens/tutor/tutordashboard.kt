package com.met.peered.ui.theme.screens.tutor

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.R
import com.met.peered.navigation.ROUTE_ADD_SESSION
import com.met.peered.navigation.ROUTE_TUTOR
import com.met.peered.navigation.ROUTE_TUTOR_PROFILE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorDashboard(navController: NavHostController) {
    val navItems = listOf("Home", "Sessions", "Profile")
    val navIcons = listOf(Icons.Default.Home, Icons.Default.List, Icons.Default.Person)
    val navRoutes = listOf(ROUTE_TUTOR, ROUTE_ADD_SESSION, ROUTE_TUTOR_PROFILE)
    var selectedIndex by remember { mutableStateOf(0) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                contentColor = Color(0xFF1565C0)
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
                            selectedIconColor = Color(0xFF1565C0),
                            selectedTextColor = Color(0xFF1565C0),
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
                .background(Color(0xFFF5F9FF))
                .padding(16.dp)
        ) {
            Text(
                "Welcome back, Tutor!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                "Your dashboard at a glance.",
//                fontSize = 16.sp,
//                color = Color(0xFF6A7383)
//            )
            Spacer(modifier = Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Scheduled Sessions",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        color = Color(0xFF1565C0)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Ready for your next session? View and manage them here.",
                        color = Color(0xFF6A7383)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate(ROUTE_ADD_SESSION) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Manage Sessions", color = Color.White)
                    }
                }
            }

            Text(
                "Your Students",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color(0xFF1565C0)
            )
            Spacer(modifier = Modifier.height(12.dp))

            val students = listOf("Alice", "Brian", "Charles", "Diana", "Eve", "Frank", "Grace")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(students) { name ->
                    Card(
                        modifier = Modifier.width(100.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.student),
                                contentDescription = "Student",
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                name,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }

    // Moved the logout dialog to a more suitable place
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout") },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    // authViewModel.logout() // Use this when you have the AuthViewModel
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
fun TutorDashboardPreview() {
    TutorDashboard(navController = rememberNavController())
}


package com.met.peered.ui.theme.screens.student


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

    Scaffold(
        bottomBar = {
            NavigationBar {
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
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF9FFF5)) // light green background
                .padding(16.dp)
        ) {
            Text(
                "Student Dashboard",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32) // deep green
            )
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)), // soft green
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Available Tutors", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Browse tutors and book sessions easily.")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { /* nav to tutor list */ },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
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
            Spacer(modifier = Modifier.height(10.dp))

            val sessions = listOf("Math - Tomorrow 10AM", "English - Friday 2PM", "Science - Monday 11AM")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(sessions) { session ->
                    Card(
                        modifier = Modifier.width(160.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.tutor),
                                contentDescription = "Tutor",
                                modifier = Modifier.size(56.dp).clip(CircleShape)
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
}

@Preview(showBackground = true)
@Composable
fun StudentDashboardPreview() {
    StudentDashboard(navController = rememberNavController())
}

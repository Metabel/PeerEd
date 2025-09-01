package com.met.peered.ui.screens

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
import com.met.peered.navigation.ROUTE_TUTOR
import com.met.peered.navigation.ROUTE_TUTOR_PROFILE
import com.met.peered.navigation.ROUTE_TUTOR_SESSION
import com.met.peered.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorDashboard(navController: NavHostController) {

    val navItems = listOf("Home", "Sessions", "Profile")
    val navIcons = listOf(Icons.Default.Home, Icons.Default.List, Icons.Default.Person)
    val navRoutes = listOf(ROUTE_TUTOR, ROUTE_TUTOR_SESSION, ROUTE_TUTOR_PROFILE)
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
                .background(Color(0xFFF5F9FF)) // light blue background
                .padding(16.dp)
        ) {
            Text(
                "Tutor Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0) // deep blue
            )
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)), // soft blue
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Scheduled Sessions", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Manage your sessions in the Session tab.")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { /* nav to session */ },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
                    ) {
                        Text("Manage Sessions", color = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Your Students", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1565C0))
            Spacer(modifier = Modifier.height(10.dp))

            val students = listOf("Alice", "Brian", "Charles", "Diana", "Eve")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(students) { name ->
                    Card(
                        modifier = Modifier.width(140.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.student),
                                contentDescription = "Student",
                                modifier = Modifier.size(56.dp).clip(CircleShape)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(name, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TutorDashboardPreview() {
    TutorDashboard(navController = rememberNavController())
}

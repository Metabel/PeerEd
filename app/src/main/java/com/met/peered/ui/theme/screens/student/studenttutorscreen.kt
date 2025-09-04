package com.met.peered.ui.theme.screens.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.models.Person
import com.met.peered.navigation.ROUTE_BOOK_SESSION
import com.met.peered.viewmodel.SessionViewModel

@Composable
fun StudentTutorsScreen(
    navController: NavHostController,
    sessionViewModel: SessionViewModel = viewModel()
) {
    var tutors by remember { mutableStateOf(listOf<Person>()) }

    // Fetch all tutors (assume role = "tutor") on launch
    LaunchedEffect(Unit) {
        sessionViewModel.fetchSessionsForAllTutors() // This updates sessions, but we can extract tutor list
        // For simplicity, simulate fetching distinct tutors
        tutors = sessionViewModel.sessions.value
            .mapNotNull { it.tutor_id } // get tutor ids
            .distinct()
            .map { tutorId -> Person(fullname = tutorId, email = "$tutorId@email.com", role = "tutor") }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FFF5))
            .padding(16.dp)
    ) {
        Text(
            "Available Tutors",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Browse tutors and book sessions easily",
            fontSize = 16.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(tutors) { tutor ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(tutor.fullname, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Role: ${tutor.role.capitalize()}", fontSize = 14.sp, color = Color.Gray)
                        }

                        Button(
                            onClick = { navController.navigate(ROUTE_BOOK_SESSION) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                        ) {
                            Text("Book", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

//@Composable
//@Preview(showBackground = true)
//fun StudentTutorsPreview() {
//    StudentTutorsScreen(navController = rememberNavController())
//}

package com.met.peered.ui.theme.screens.tutor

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

data class Session(
    val title: String,
    val student: String,
    val time: String
)

@Composable
fun TutorSessionsScreen(navController: NavHostController) {
    val sessions = remember {
        mutableStateListOf(
            Session("Math Tutoring", "Alice", "Tomorrow 10AM"),
            Session("English Revision", "Brian", "Friday 2PM"),
            Session("Science Lab", "Charles", "Monday 11AM")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F9FF))
            .padding(16.dp)
    ) {
        Text(
            "Manage Your Sessions",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1565C0)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { /* Navigate to add new session screen */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
        ) {
            Text("Add New Session", color = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Scheduled Sessions",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1565C0)
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(sessions) { session ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(session.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Student: ${session.student}", fontSize = 14.sp, color = Color.Gray)
                        Text("Time: ${session.time}", fontSize = 14.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextButton(onClick = { /* Edit session */ }) {
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            TextButton(onClick = { /* Delete session */ }) {
                                Text("Delete", color = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TutorSessionPreview() {
    TutorSessionsScreen(rememberNavController())
}

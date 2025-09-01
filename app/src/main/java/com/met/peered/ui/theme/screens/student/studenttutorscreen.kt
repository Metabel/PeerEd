package com.met.peered.ui.theme.screens.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.met.peered.R

data class Tutor(
    val name: String,
    val subject: String,
    val nextSession: String
)

@Composable
fun StudentTutorsScreen(navController: NavHostController) {
    val tutors = remember {
        mutableStateListOf(
            Tutor("Alice", "Math", "Tomorrow 10AM"),
            Tutor("Brian", "English", "Friday 2PM"),
            Tutor("Charles", "Science", "Monday 11AM"),
            Tutor("Diana", "History", "Wednesday 1PM")
        )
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
                        // Placeholder profile image
                        Image(
                            painter = painterResource(id = R.drawable.tutor),
                            contentDescription = "Tutor Avatar",
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(tutor.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Subject: ${tutor.subject}", fontSize = 14.sp, color = Color.Gray)
                            Text("Next Session: ${tutor.nextSession}", fontSize = 14.sp, color = Color.Gray)
                        }

                        Button(
                            onClick = { /* Book session */ },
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

@Preview(showBackground = true)
@Composable
fun StudentTutorsPreview() {
    StudentTutorsScreen(rememberNavController())
}


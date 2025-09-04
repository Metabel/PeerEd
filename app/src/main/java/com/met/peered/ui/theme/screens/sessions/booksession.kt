package com.met.peered.ui.theme.screens.sessions

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.met.peered.R
import com.met.peered.viewmodel.SessionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookSessionScreen(
    navController: NavHostController,
    sessionViewModel: SessionViewModel,
    studentId: String

) {
    val sessions by sessionViewModel.sessions.collectAsState()

    // Fetch sessions when the screen is opened
    LaunchedEffect(Unit) {
        sessionViewModel.fetchSessionsForAllTutors()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Book a Session", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2E7D32),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF9FFF5))
                .padding(16.dp)
        ) {
            if (sessions.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No available sessions right now.", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(sessions.filter { !it.is_booked }) { session ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    sessionViewModel.bookSession(session.id!!, studentId)
                                },
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(6.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Tutor image
                                Image(
                                    painter = painterResource(id = R.drawable.tutor),
                                    contentDescription = "Tutor Image",
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                // Session details
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        session.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        session.description,
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                    Text(
                                        "Time: ${session.time}",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                // Book button
                                Button(
                                    onClick = {
                                        sessionViewModel.bookSession(session.id!!, studentId)
                                    },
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
    }
}

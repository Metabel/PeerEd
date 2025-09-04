package com.met.peered.ui.theme.screens.sessions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.met.peered.models.Session
import com.met.peered.navigation.ROUTE_ADD_SESSION
import com.met.peered.navigation.ROUTE_UPDATE_SESSION
import com.met.peered.viewmodel.SessionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListSessionScreen(
    navController: NavHostController,
    sessionViewModel: SessionViewModel,
    tutorId: String
) {
    val sessions by sessionViewModel.sessions.collectAsState()

    // Fetch data and enable realtime listener
    LaunchedEffect(tutorId) {
        //sessionViewModel.startRealtimeSessionListener(tutorId)
        sessionViewModel.fetchSessions(tutorId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Sessions", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1565C0),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                // Corrected navigation to simply go to the add session screen
                onClick = { navController.navigate(ROUTE_ADD_SESSION) },
                containerColor = Color(0xFF1565C0)
            ) {
                Text("+", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { innerPadding ->
        if (sessions.isEmpty()) {
            // Show message when there are no sessions
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("No sessions yet. Add one to get started!", color = Color.Gray)
            }
        } else {
            // Display the list of sessions
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F9FF))
                    .padding(innerPadding)
            ) {
                items(sessions) { session ->
                    SessionItem(
                        session = session,
                        onEdit = { navController.navigate("$ROUTE_UPDATE_SESSION/${session.id}") },
                        onDelete = { sessionViewModel.deleteSession(session.id ?: "") }
                    )
                }
            }
        }
    }
}

@Composable
fun SessionItem(session: Session, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = session.title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF1565C0)
            )
            Text(session.description, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Time: ${session.time}", fontSize = 14.sp)

                Row {
                    IconButton(onClick = onEdit) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit",
                            tint = Color(0xFF1565C0)
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = Color.Red
                        )
                    }
                }
            }
        }
    }
}

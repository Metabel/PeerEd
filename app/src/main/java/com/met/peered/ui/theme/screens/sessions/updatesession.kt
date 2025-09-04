package com.met.peered.ui.theme.screens.sessions

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.met.peered.viewmodel.SessionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateSessionScreen(
    navController: NavHostController,
    sessionViewModel: SessionViewModel,
    sessionId: String
) {
    val sessions by sessionViewModel.sessions.collectAsState()
    val session = sessions.find { it.id == sessionId }

    // Form state
    var title by remember { mutableStateOf(session?.title ?: "") }
    var description by remember { mutableStateOf(session?.description ?: "") }
    var time by remember { mutableStateOf(session?.time ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Session", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1565C0),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        if (session != null) {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Top
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = time,
                    onValueChange = { time = it },
                    label = { Text("Time") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val updatedSession = session.copy(
                            title = title.trim(),
                            description = description.trim(),
                            time = time.trim()
                        )
                        sessionViewModel.updateSession(sessionId, updatedSession)
                        navController.popBackStack() // Navigate back
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
                ) {
                    Text("Update Session", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            // If session not found
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Session not found.",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

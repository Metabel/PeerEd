package com.met.peered.ui.theme.screens.sessions

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.models.Session
import com.met.peered.viewmodel.SessionViewModel
import java.util.Date

// ---------- RUNTIME COMPOSABLE ---------- //
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSessionScreen(
    navController: NavHostController,
    tutorId: String,
    studentId: String,
    sessionViewModel: SessionViewModel
) {
    // Get the ViewModel using the `viewModel()` function.
    // This is the correct way to instantiate a ViewModel in Compose.
    val sessionViewModel: SessionViewModel = viewModel()

    AddSessionContent(
        tutorId = tutorId,
        studentId = studentId,
        onSave = { session ->
            // Save to database using your real ViewModel
            sessionViewModel.addSession(session)
            // Go back to previous screen
            navController.popBackStack()
        }
    )
}

// ---------- UI ONLY - NO DATABASE HERE ---------- //
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSessionContent(
    tutorId: String,
    studentId: String,
    onSave: (Session) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Session", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1565C0),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = time,
                onValueChange = { time = it },
                label = { Text("Time") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    // Build new session object
                    val newSession = Session(
                        tutor_id = tutorId,
                        student_id = studentId,
                        title = title.trim(),
                        description = description.trim(),
                        time = time.trim(),
                        created_at = Date().toString()
                    )
                    onSave(newSession)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
            ) {
                Text("Save Session", color = Color.White)
            }
        }
    }
}

// ---------- PREVIEW - MOCK DATA ---------- //
@Preview(showBackground = true)
@Composable
fun AddSessionPreview() {
    AddSessionContent(
        tutorId = "preview-tutor-id",
        studentId = "preview-student-id",
        onSave = { /* do nothing in preview */ }
    )
}

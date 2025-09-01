package com.met.peered.ui.theme.screens.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.models.Person
import com.met.peered.viewmodel.AuthViewModel

@Composable
fun StudentProfileScreen(
    navController: NavHostController
) {
    val context = LocalContext.current
    val authViewModel = AuthViewModel(navController, context)

    var student by remember { mutableStateOf<Person?>(null) }

   // LaunchedEffect(Unit) {
      //  authViewModel.getCurrentUserProfile { user ->
        //    student = user
       // }
   // }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FFF5))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Student Profile",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32)
        )

        Spacer(modifier = Modifier.height(20.dp))

        student?.let {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Full Name:", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(it.fullname, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Email:", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(it.email, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Role:", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(it.role.replaceFirstChar { char -> char.uppercase() }, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { /* Edit profile navigation */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Text("Edit Profile", color = Color.White)
            }
        } ?: run {
            Text("Loading profile...", color = Color.Gray, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentProfilePreview() {
    StudentProfileScreen(rememberNavController())
}

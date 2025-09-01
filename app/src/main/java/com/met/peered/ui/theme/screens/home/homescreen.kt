package com.met.peered.ui.theme.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.met.peered.R
//import com.met.peered.ui.nav.BottomBar
import com.met.peered.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel()
) {
    val scope = rememberCoroutineScope()
    var role by remember { mutableStateOf<String?>(null) }
    var fullname by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        scope.launch {
           // authViewModel.getUserRole { role = it }
          //  authViewModel.getUserFullname { fullname = it }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text("Welcome to PeerEd", fontSize = 20.sp) },
                actions = {
                    IconButton(onClick = { /* navigate to notifications screen if you add one */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                }
            )
        },
        bottomBar = {
            (navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HeaderSection(fullname ?: "User")
        }
    }
}

@Composable
private fun HeaderSection(username: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Welcome back,", fontSize = 16.sp, color = Color.Gray)
            Text(username, fontWeight = FontWeight.Bold, fontSize = 24.sp)
        }
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile picture",
            modifier = Modifier.size(48.dp).clip(CircleShape)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    Box(modifier = Modifier.background(color = Color.White)) {
        HomeScreen(
            navController = rememberNavController(),
            authViewModel = AuthViewModel(rememberNavController(), androidx.compose.ui.platform.LocalContext.current)
        )
    }
}

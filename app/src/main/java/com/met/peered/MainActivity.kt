package com.met.peered

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.met.peered.navigation.AppNavHost
import com.met.peered.ui.theme.PeerEdTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PeerEdTheme {
                AppNavHost()
                }
            }
        }
    }






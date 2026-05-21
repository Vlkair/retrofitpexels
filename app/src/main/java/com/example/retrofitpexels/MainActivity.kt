package com.example.retrofitpexels

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.retrofitpexels.ui.theme.RetrofitPexelsTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitPexelsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PexelsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
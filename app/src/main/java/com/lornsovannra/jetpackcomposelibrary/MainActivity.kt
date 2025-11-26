package com.lornsovannra.jetpackcomposelibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.lornsovannra.image_preview.ImagePreview
import com.lornsovannra.jetpackcomposelibrary.ui.theme.JetpackComposeLibraryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeLibraryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ImagePreview(
                        "Welcome to Image Preview\nby Lorn Sovannra ❤️",
                        containerModifier = Modifier.fillMaxSize().padding(innerPadding)
                    )
                }
            }
        }
    }
}
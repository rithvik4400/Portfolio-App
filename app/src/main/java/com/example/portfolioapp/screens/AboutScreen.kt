package com.example.portfolioapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AboutScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF8E24AA), Color(0xFFCE93D8))
                )
            )
            .padding(20.dp)
    ) {

        Text(
            text = "About Me",
            fontSize = 28.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Hello! I'm Rithvik Chowdary, an Information Science Engineering student passionate about Android development, AI technologies, and building modern mobile applications. I enjoy designing creative user interfaces and solving real-world problems using technology.",
            fontSize = 18.sp,
            color = Color.White
        )
    }
}
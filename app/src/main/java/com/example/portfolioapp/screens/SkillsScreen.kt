package com.example.portfolioapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SkillsScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text("My Skills", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(20.dp))

        SkillItem("Kotlin", 0.8f)
        SkillItem("Android Studio", 0.9f)
        SkillItem("Jetpack Compose", 0.7f)
        SkillItem("JavaScript", 0.7f)
        SkillItem("Python", 0.8f)
    }
}

@Composable
fun SkillItem(skillName: String, progress: Float) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(skillName, fontSize = 18.sp)

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text("${(progress * 100).toInt()}%")
        }
    }
}
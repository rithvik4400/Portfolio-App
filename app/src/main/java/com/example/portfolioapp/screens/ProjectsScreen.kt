package com.example.portfolioapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolioapp.R

@Composable
fun ProjectsScreen() {

    Column(
        modifier = Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text("Projects", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(20.dp))

        ProjectCard(
            "Smart Health Assistant",
            "AI-based health recommendation Android application.",
            R.drawable.smart_health
        )

        ProjectCard(
            "IoT Smart Refrigerator",
            "IoT system to monitor food storage and expiry dates.",
            R.drawable.smart_fridge
        )
    }
}

@Composable
fun ProjectCard(title: String, description: String, image: Int) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        onClick = { expanded = !expanded }
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(title, fontSize = 20.sp)

            if (expanded) {

                Spacer(modifier = Modifier.height(10.dp))

                Image(
                    painter = painterResource(image),
                    contentDescription = title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(description)
            }
        }
    }
}
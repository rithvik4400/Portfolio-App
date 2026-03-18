package com.example.portfolioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.portfolioapp.screens.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()
            val currentRoute =
                navController.currentBackStackEntryAsState().value?.destination?.route

            Scaffold(

                bottomBar = {

                    NavigationBar {

                        NavigationBarItem(
                            selected = currentRoute == "home",
                            onClick = { navController.navigate("home") },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                            label = { Text("Home") }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "about",
                            onClick = { navController.navigate("about") },
                            icon = { Icon(Icons.Default.Person, contentDescription = "About") },
                            label = { Text("About") }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "skills",
                            onClick = { navController.navigate("skills") },
                            icon = { Icon(Icons.Default.Star, contentDescription = "Skills") },
                            label = { Text("Skills") }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "projects",
                            onClick = { navController.navigate("projects") },
                            icon = { Icon(Icons.Default.Work, contentDescription = "Projects") },
                            label = { Text("Projects") }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "contact",
                            onClick = { navController.navigate("contact") },
                            icon = { Icon(Icons.Default.Email, contentDescription = "Contact") },
                            label = { Text("Contact") }
                        )
                    }
                }

            ) { padding ->

                NavHost(
                    navController = navController,
                    startDestination = "splash",
                    modifier = Modifier.padding(padding)
                ) {

                    composable("splash") { SplashScreen(navController) }
                    composable("home") { HomeScreen(navController) }
                    composable("about") { AboutScreen() }
                    composable("skills") { SkillsScreen() }
                    composable("projects") { ProjectsScreen() }
                    composable("contact") { ContactScreen() }
                }
            }
        }
    }
}
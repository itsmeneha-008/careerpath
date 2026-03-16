package com.example.careerpath

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.careerpath.data.Branch
import com.example.careerpath.data.UserProfile
import com.example.careerpath.data.Year
import com.example.careerpath.ui.theme.screens.*
import com.example.careerpath.ui.theme.CareerpathTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CareerpathTheme {
                val navController = rememberNavController()

                var userProfile by remember {
                    mutableStateOf(
                        UserProfile(
                            name = "Neha N",
                            email = "john.doe@university.edu",
                            branch = Branch.ECE,
                            year = Year.SECOND
                        )
                    )
                }

                Scaffold(
                    bottomBar = {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentDestination = navBackStackEntry?.destination

                        if (currentDestination?.route != "login") {
                            NavigationBar {
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                    label = { Text("Home") },
                                    selected = currentDestination?.hierarchy?.any { it.route == "home" } == true,
                                    onClick = {
                                        navController.navigate("home") {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Place, contentDescription = "Roadmap") },
                                    label = { Text("Roadmap") },
                                    selected = currentDestination?.hierarchy?.any {
                                        it.route?.startsWith("branch") == true ||
                                                it.route?.startsWith("year") == true ||
                                                it.route?.startsWith("roadmap") == true
                                    } == true,
                                    onClick = {
                                        navController.navigate("branch_selection") {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            LoginScreen(onLogin = { navController.navigate("home") })
                        }

                        composable("home") {
                            HomeScreen(
                                user = userProfile,
                                onUpdate = { updatedProfile -> userProfile = updatedProfile },
                                onLogout = {
                                    navController.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable("branch_selection") {
                            BranchSelectionScreen(onBranchSelected = { branchId ->
                                navController.navigate("year_selection/$branchId")
                            })
                        }

                        composable("year_selection/{branchId}") { backStackEntry ->
                            val branchId = backStackEntry.arguments?.getString("branchId")
                            YearSelectionScreen(
                                branchId = branchId,
                                onYearSelected = { year ->
                                    navController.navigate("roadmap/$branchId/$year")
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("roadmap/{branchId}/{year}") { backStackEntry ->
                            val branchId = backStackEntry.arguments?.getString("branchId")
                            val year = backStackEntry.arguments?.getString("year")
                            RoadmapScreen(
                                branchId = branchId,
                                year = year,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}

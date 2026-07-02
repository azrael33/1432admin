package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.MockRepository
import com.example.ui.theme.*
import com.example.ui.components.ThemeSwitcherButton

import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold700

@Composable
fun MainScreen(repository: MockRepository, onChangeTheme: (Int) -> Unit) {
    val navController = rememberNavController()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Gold Gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Gold300, Gold500, Gold700)
                        )
                    )
            )

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    val items = listOf(
                        "dashboard" to "خانه",
                        "events" to "ایونت‌ها",
                        "requests" to "درخواست‌ها",
                        "users" to "کاربرها",
                        "profile" to "پروفایل"
                    )

                    val icons = listOf(
                        Icons.Default.Home,
                        Icons.Default.Event,
                        Icons.Default.List,
                        Icons.Default.Person,
                        Icons.Default.Person // Fallback icon
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 0.dp,
                        shadowElevation = 8.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = Slate500,
                            tonalElevation = 0.dp,
                            modifier = Modifier.height(80.dp)
                        ) {
                            items.forEachIndexed { index, item ->
                                val isSelected = currentRoute == item.first || (currentRoute?.startsWith(item.first) == true)
                                NavigationBarItem(
                                    icon = { 
                                        Icon(
                                            imageVector = icons[index], 
                                            contentDescription = item.second,
                                            modifier = Modifier.size(24.dp)
                                        ) 
                                    },
                                    label = { 
                                        Text(
                                            text = item.second,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        ) 
                                    },
                                    selected = isSelected,
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = Gold500,
                                        selectedTextColor = Gold500,
                                        unselectedIconColor = Slate400,
                                        unselectedTextColor = Slate400,
                                        indicatorColor = MaterialTheme.colorScheme.surface
                                    ),
                                    onClick = {
                                        if (currentRoute != item.first) {
                                            navController.navigate(item.first) {
                                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = "dashboard",
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable("dashboard") { DashboardScreen(repository) }
                    composable("events") { EventsScreen(repository, navController) }
                    composable("create_event") { CreateEventScreen(repository, navController) }
                    composable("edit_event/{eventId}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("eventId")
                        EditEventScreen(repository, navController, id)
                    }
                    composable("event_detail_admin/{eventId}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("eventId")
                        EventDetailAdminScreen(repository, navController, id)
                    }
                    composable("event_participants/{eventId}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("eventId")
                        EventParticipantsScreen(navController, id)
                    }
                    composable("requests") { RequestsScreen(repository) }
                    composable("users") { UsersScreen(repository, navController) }
                    composable("user_detail/{userId}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("userId")
                        UserDetailScreen(repository, navController, id)
                    }
                    composable("profile") { ProfileScreen(repository, onChangeTheme, navController) }
                    composable("announcements") { AnnouncementsScreen(navController) }
                }
            }
        }
        
        // Fixed Theme Switcher in the top area (TopStart = Left in RTL)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            contentAlignment = Alignment.TopStart
        ) {
            ThemeSwitcherButton(onChangeTheme = onChangeTheme)
        }
    }
}

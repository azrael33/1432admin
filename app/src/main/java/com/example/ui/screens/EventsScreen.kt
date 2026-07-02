package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.MockRepository
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate500

@Composable
fun EventsScreen(repository: MockRepository, navController: NavController) {
    // Force refresh
    var refreshKey by remember { mutableStateOf(0) }
    val events = remember(refreshKey) { repository.getEvents() }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("create_event") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "ایونت جدید بساز")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "ایونت‌ها",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            
            items(events) { event ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("event_detail_admin/${event.id}") },
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column {
                        if (event.eventImageUrl.isNotEmpty()) {
                            AsyncImage(
                                model = event.eventImageUrl,
                                contentDescription = "عکس ایونت",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .background(Slate200),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("بدون عکس", color = Slate500)
                            }
                        }

                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = event.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Badge(
                                    containerColor = when(event.status) {
                                        "active" -> Color(0xFF16A34A)
                                        "full" -> Color(0xFFEA580C)
                                        "cancelled" -> Color(0xFFEF4444)
                                        else -> Slate500
                                    }
                                ) {
                                    Text(
                                        text = when(event.status) {
                                            "active" -> "فعال"
                                            "full" -> "تکمیل"
                                            "cancelled" -> "لغو شده"
                                            else -> event.status
                                        },
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "${event.date} - ${event.time}", color = Slate500)
                            Text(text = event.location, color = Slate500)
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Badge(containerColor = if (event.isPaid) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary) {
                                        Text(if (event.isPaid) "پولی" else "رایگان", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                                    }
                                    Text(text = "${event.currentParticipantsCount}/${event.capacity} نفر", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                TextButton(onClick = { navController.navigate("edit_event/${event.id}") }) {
                                    Text("ویرایش")
                                }
                                TextButton(onClick = { navController.navigate("event_participants/${event.id}") }) {
                                    Text("شرکت‌کننده‌ها")
                                }
                                TextButton(
                                    onClick = { 
                                        repository.deleteEvent(event.id) 
                                        refreshKey++
                                    },
                                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                                ) {
                                    Text("حذف")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

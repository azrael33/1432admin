package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MockRepository

@Composable
fun RequestsScreen(repository: MockRepository) {
    // Force recomposition when requests change
    var refreshKey by remember { mutableStateOf(0) }
    val requests = remember(refreshKey) { repository.getRequests() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "درخواست‌های پولی",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "منتظر تأیید",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(requests) { request ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "کاربر: ${request.userName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(text = "ایونت: ${request.eventTitle}")
                        Text(text = "مبلغ: ${request.amount} تومان")
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        when (request.status) {
                            "pending" -> {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = { 
                                        repository.approveRequest(request.id)
                                        refreshKey++
                                    }) {
                                        Text("تأییدش کن")
                                    }
                                    OutlinedButton(onClick = { 
                                        repository.rejectRequest(request.id)
                                        refreshKey++
                                    }) {
                                        Text("ردش کن")
                                    }
                                }
                            }
                            "approved" -> {
                                Text("این درخواست تأیید شد", color = MaterialTheme.colorScheme.primary)
                            }
                            "rejected" -> {
                                Text("این درخواست رد شد", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }
        }
    }
}

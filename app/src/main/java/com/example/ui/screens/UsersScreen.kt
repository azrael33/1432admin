package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.data.MockRepository

@Composable
fun UsersScreen(repository: MockRepository, navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    val allUsers = repository.getUsers()
    val users = if (searchQuery.isEmpty()) allUsers else allUsers.filter { it.name.contains(searchQuery, ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "کاربرها",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("جستجوی کاربر") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(users) { user ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("user_detail/${user.id}") }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = user.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = user.phone, style = MaterialTheme.typography.bodyMedium)
                        }
                        Badge(containerColor = if (user.approved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error) {
                            Text(if (user.approved) "تأیید شده" else "در انتظار", modifier = Modifier.padding(4.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserDetailScreen(repository: MockRepository, navController: NavController, userId: String?) {
    val user = repository.getUsers().find { it.id == userId }

    if (user == null) {
        Text("کاربر پیدا نشد", modifier = Modifier.padding(16.dp))
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "جزئیات کاربر",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "نام: ${user.name}", style = MaterialTheme.typography.titleLarge)
                Text(text = "شماره: ${user.phone}")
                Text(text = "نقش: ${user.role}")
                Text(text = "وضعیت: ${if (user.approved) "تأیید شده" else "در انتظار تأیید"}")
            }
        }

        Text(
            text = "ایونت‌های این کاربر",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp)
        )
        // Mock list
        Card(modifier = Modifier.fillMaxWidth()) {
            Text("هنوز ایونتی نداره", modifier = Modifier.padding(16.dp))
        }

        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("بازگشت")
        }
    }
}

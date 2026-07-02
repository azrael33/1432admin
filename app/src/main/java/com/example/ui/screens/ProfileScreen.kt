package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.MockRepository

@Composable
fun ProfileScreen(repository: MockRepository, onChangeTheme: (Int) -> Unit, navController: NavController) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    var selectedTheme by remember { mutableStateOf(sharedPref.getInt("theme_mode", 0)) }
    val currentUser = repository.currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        if (currentUser?.profileImageUrl?.isNotEmpty() == true) {
            AsyncImage(
                model = currentUser.profileImageUrl,
                contentDescription = "عکس پروفایل",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
        } else {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(100.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = currentUser?.displayName?.firstOrNull()?.toString() ?: "A", 
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Text(
            text = currentUser?.displayName ?: "کاربر نامشخص",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        if (currentUser?.role == "admin" && !currentUser.phoneNumber.isNullOrEmpty()) {
            Text(
                text = currentUser.phoneNumber,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Badge(containerColor = if (currentUser?.role == "creator") MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary) {
            Text(if (currentUser?.role == "creator") "سازنده" else "ادمین", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
        }

        Spacer(modifier = Modifier.height(32.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "ظاهر برنامه", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                
                val options = listOf("دنبال گوشی", "روشن", "تاریک")
                options.forEachIndexed { index, option ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        RadioButton(
                            selected = selectedTheme == index,
                            onClick = { 
                                selectedTheme = index
                                onChangeTheme(index) 
                            }
                        )
                        Text(text = option)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = { navController.navigate("profile_setup") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ویرایش پروفایل")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {
                repository.currentUser = null
                navController.navigate("admin_login_selection") {
                    popUpTo(0) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
        ) {
            Text("خروج از حساب")
        }
    }
}

@Composable
fun AnnouncementsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("اعلان‌ها", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text("هنوز اعلانی نداریم.")
    }
}

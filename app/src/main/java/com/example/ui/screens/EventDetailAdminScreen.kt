package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate500

@Composable
fun EventDetailAdminScreen(repository: MockRepository, navController: NavController, eventId: String?) {
    val event = repository.getEvents().find { it.id == eventId }
    val context = LocalContext.current

    if (event == null) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("ایونت پیدا نشد")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("بازگشت")
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (event.eventImageUrl.isNotEmpty()) {
            AsyncImage(
                model = event.eventImageUrl,
                contentDescription = "عکس ایونت",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Slate200),
                contentAlignment = Alignment.Center
            ) {
                Text("بدون عکس", color = Slate500)
            }
        }

        Text(
            text = event.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(text = event.description, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("تاریخ: ${event.date}")
                Text("ساعت: ${event.time}")
                Text("ظرفیت: ${event.currentParticipantsCount} / ${event.capacity}")
                Text("وضعیت: ${if (event.isPaid) "پولی (${event.price} تومان)" else "رایگان"}")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("لوکیشن: ${event.location}")
                if (event.locationLink.isNotEmpty()) {
                    Button(
                        onClick = {
                            try {
                                val uri = Uri.parse(event.locationLink)
                                val intent = Intent(Intent.ACTION_VIEW, uri)
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                // Ignore or show toast
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Map, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("باز کردن لوکیشن")
                    }
                } else {
                    Text("لینک لوکیشن ثبت نشده", color = Slate500)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { navController.navigate("edit_event/${event.id}") },
                modifier = Modifier.weight(1f)
            ) {
                Text("ویرایش ایونت")
            }
            OutlinedButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.weight(1f)
            ) {
                Text("بازگشت")
            }
        }
    }
}

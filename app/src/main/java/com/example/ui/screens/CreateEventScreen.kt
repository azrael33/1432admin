package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.data.Event
import com.example.data.MockRepository
import com.example.ui.theme.Slate200
import java.util.UUID

@Composable
fun CreateEventScreen(repository: MockRepository, navController: NavController) {
    EventForm(
        titleText = "ایونت جدید بساز",
        buttonText = "ایونت رو بساز",
        onSave = { event ->
            repository.addEvent(event.copy(id = UUID.randomUUID().toString()))
            navController.popBackStack()
        },
        onCancel = { navController.popBackStack() }
    )
}

@Composable
fun EditEventScreen(repository: MockRepository, navController: NavController, eventId: String?) {
    val event = repository.getEvents().find { it.id == eventId }
    
    if (event == null) {
        Text("ایونت پیدا نشد", modifier = Modifier.padding(16.dp))
        return
    }

    EventForm(
        titleText = "ویرایش ایونت",
        buttonText = "ذخیره تغییرات",
        initialEvent = event,
        onSave = { updatedEvent ->
            repository.deleteEvent(event.id)
            repository.addEvent(updatedEvent)
            navController.popBackStack()
        },
        onCancel = { navController.popBackStack() },
        onDelete = {
            repository.deleteEvent(event.id)
            navController.popBackStack()
        }
    )
}

@Composable
fun EventForm(
    titleText: String,
    buttonText: String,
    initialEvent: Event? = null,
    onSave: (Event) -> Unit,
    onCancel: () -> Unit,
    onDelete: (() -> Unit)? = null
) {
    var title by remember { mutableStateOf(initialEvent?.title ?: "") }
    var description by remember { mutableStateOf(initialEvent?.description ?: "") }
    var date by remember { mutableStateOf(initialEvent?.date ?: "") }
    var time by remember { mutableStateOf(initialEvent?.time ?: "") }
    var location by remember { mutableStateOf(initialEvent?.location ?: "") }
    var locationLink by remember { mutableStateOf(initialEvent?.locationLink ?: "") }
    var capacity by remember { mutableStateOf(initialEvent?.capacity?.toString() ?: "") }
    var isPaid by remember { mutableStateOf(initialEvent?.isPaid ?: false) }
    var price by remember { mutableStateOf(initialEvent?.price?.toString() ?: "0") }
    var eventImageUrl by remember { mutableStateOf(initialEvent?.eventImageUrl ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = titleText, style = MaterialTheme.typography.headlineMedium)

        // Event Image Picker
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Slate200)
                .clickable {
                    // MVP simulation of picking an image
                    eventImageUrl = "https://picsum.photos/400/200"
                },
            contentAlignment = Alignment.Center
        ) {
            if (eventImageUrl.isNotEmpty()) {
                AsyncImage(
                    model = eventImageUrl,
                    contentDescription = "عکس ایونت",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "تغییر عکس ایونت",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("انتخاب عکس ایونت", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("عنوان ایونت") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("توضیحات") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("تاریخ") }, modifier = Modifier.weight(1f))
            OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("ساعت") }, modifier = Modifier.weight(1f))
        }
        OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("لوکیشن") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            value = locationLink,
            onValueChange = { locationLink = it },
            label = { Text("لینک لوکیشن") },
            placeholder = { Text("مثلاً لینک گوگل‌مپ یا نشان") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(value = capacity, onValueChange = { capacity = it }, label = { Text("ظرفیت") }, modifier = Modifier.fillMaxWidth())
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("نوع ایونت:")
            Spacer(modifier = Modifier.width(16.dp))
            FilterChip(
                selected = !isPaid,
                onClick = { isPaid = false },
                label = { Text("رایگان") }
            )
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(
                selected = isPaid,
                onClick = { isPaid = true },
                label = { Text("پولی") }
            )
        }

        if (isPaid) {
            OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("قیمت") }, modifier = Modifier.fillMaxWidth())
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = {
                    onSave(
                        Event(
                            id = initialEvent?.id ?: "",
                            title = title,
                            description = description,
                            date = date,
                            time = time,
                            location = location,
                            locationLink = locationLink,
                            eventImageUrl = eventImageUrl,
                            capacity = capacity.toIntOrNull() ?: 0,
                            currentParticipantsCount = initialEvent?.currentParticipantsCount ?: 0,
                            isPaid = isPaid,
                            price = price.toLongOrNull() ?: 0,
                            status = initialEvent?.status ?: "active",
                            createdBy = initialEvent?.createdBy ?: ""
                        )
                    )
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(buttonText)
            }
            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                Text("لغو")
            }
        }

        if (onDelete != null) {
            Button(
                onClick = onDelete,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("مطمئنی میخوای حذفش کنی؟")
            }
        }
    }
}

package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ui.theme.Charcoal900
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold700
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("admin_login_selection") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Charcoal900),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Pride rainbow icon simulation
        val rainbowColors = listOf(
            androidx.compose.ui.graphics.Color(0xFFE40303),
            androidx.compose.ui.graphics.Color(0xFFFF8C00),
            androidx.compose.ui.graphics.Color(0xFFFFED00),
            androidx.compose.ui.graphics.Color(0xFF008026),
            androidx.compose.ui.graphics.Color(0xFF24408E),
            androidx.compose.ui.graphics.Color(0xFF732982)
        )

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    brush = Brush.linearGradient(rainbowColors),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
                )
                .padding(4.dp)
                .background(Charcoal900, androidx.compose.foundation.shape.RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "1432",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Black,
                color = androidx.compose.ui.graphics.Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        brush = Brush.linearGradient(
                            colors = listOf(Gold300, Gold700)
                        )
                    )
                ) {
                    append("1432")
                }
                withStyle(
                    style = SpanStyle(color = Gold100)
                ) {
                    append(" Admin")
                }
            },
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "پنل مدیریت ۱۴۳۲",
            style = MaterialTheme.typography.titleMedium,
            color = Gold300.copy(alpha = 0.8f)
        )
    }
}

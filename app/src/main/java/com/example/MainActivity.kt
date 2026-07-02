package com.example

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.data.MockRepository
import com.example.ui.AppNavigation
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val repository = MockRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            var themeState by remember { mutableStateOf(sharedPref.getInt("theme_mode", 0)) }
            
            val isDarkTheme = when (themeState) {
                1 -> false // Force Light
                2 -> true  // Force Dark
                else -> isSystemInDarkTheme() // Follow system
            }

            MyApplicationTheme(darkTheme = isDarkTheme) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNavigation(
                            repository = repository,
                            onChangeTheme = { 
                                themeState = it
                                sharedPref.edit().putInt("theme_mode", it).apply()
                            }
                        )
                    }
                }
            }
        }
    }
}

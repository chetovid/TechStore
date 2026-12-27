package com.example.techstore

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.techstore.navigation.AppNavigation
import com.example.techstore.ui.theme.TechStoreTheme

@Composable
fun App() {
    TechStoreTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            AppNavigation()
        }
    }
}
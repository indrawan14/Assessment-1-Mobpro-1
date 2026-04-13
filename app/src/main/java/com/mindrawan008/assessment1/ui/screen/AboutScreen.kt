package com.mindrawan008.assessment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun AboutScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Tentang Aplikasi")
        Text("Aplikasi daftar harga rokok sederhana")
    }
}
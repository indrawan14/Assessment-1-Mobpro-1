package com.mindrawan008.assessment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavHostController) {

    Column {

        TopAppBar(
            title = { Text("Tentang Aplikasi") },
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Aplikasi Daftar Rokok",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Text(
                text = "Aplikasi ini digunakan untuk mencatat daftar harga rokok secara sederhana. " +
                        "Pengguna dapat menambahkan nama rokok, harga, serta gambar, kemudian menyimpannya " +
                        "dan membagikannya ke aplikasi lain.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
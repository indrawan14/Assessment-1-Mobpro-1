package com.mindrawan008.assessment1.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import android.content.Intent
import androidx.compose.ui.platform.LocalContext

@Composable
fun MainScreen(navController: NavHostController) {

    var nama by rememberSaveable { mutableStateOf("") }
    var harga by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf("") }
    var isErrorNama by rememberSaveable { mutableStateOf(false) }
    var isErrorHarga by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Daftar Rokok",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Rokok") },
            isError = isErrorNama,
            supportingText = {
                if (isErrorNama) Text("Masukkan nama")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )

        OutlinedTextField(
            value = harga,
            onValueChange = {
                if (it.all { char -> char.isDigit() }) {
                    harga = it
                }
            },
            label = { Text("Harga") },
            isError = isErrorHarga,
            supportingText = {
                if (isErrorHarga) Text("Masukkan harga ")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        Button(
            onClick = {
                isErrorNama = nama.length < 2 || nama.length > 20

                val hargaInt = harga.toIntOrNull()

                isErrorHarga = harga.isEmpty() ||
                        hargaInt == null ||
                        hargaInt < 5000 ||
                        hargaInt > 2000000

                if (!isErrorNama && !isErrorHarga) {
                    result = "$nama - Rp $harga"
                }
            },
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Text("Simpan")
        }

        if (result.isNotEmpty()) {
            Text("$result")
        }

        Button(onClick = {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, result)
            context.startActivity(Intent.createChooser(intent, "Share via"))
        }) {
            Text("Bagikan")
        }
        Button(onClick = {
            navController.navigate("about")
        }) {
            Text("Tentang")
        }
    }
}
package com.mindrawan008.assessment1.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import coil.compose.rememberAsyncImagePainter
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.core.net.toUri

data class Rokok(
    val nama: String,
    val harga: String,
    val gambar: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {

    var nama by rememberSaveable { mutableStateOf("") }
    var harga by rememberSaveable { mutableStateOf("") }
    var isErrorNama by rememberSaveable { mutableStateOf(false) }
    var isErrorHarga by rememberSaveable { mutableStateOf(false) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val listRokok = rememberSaveable {
        mutableStateListOf<Rokok>()
    }

    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Column(modifier = Modifier.fillMaxSize()) {

        TopAppBar(
            title = { Text("Daftar Rokok") },
            actions = {
                IconButton(onClick = {
                    navController.navigate("about")
                }) {
                    Icon(Icons.Default.Info, contentDescription = "About")
                }
            }
        )

        Column(modifier = Modifier.padding(16.dp)) {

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
                    if (isErrorHarga) Text("Masukkan harga")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            )

            Button(
                onClick = {
                    launcher.launch("image/*")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Text("Pilih Gambar")
            }

            imageUri?.let {
                Image(
                    painter = rememberAsyncImagePainter(it),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .padding(bottom = 16.dp)
                )
            }

            Button(
                onClick = {
                    isErrorNama = nama.length !in 2..20

                    val hargaInt = harga.toIntOrNull()

                    isErrorHarga = harga.isEmpty() ||
                            hargaInt == null ||
                            hargaInt < 5000 ||
                            hargaInt > 2000000

                    if (!isErrorNama && !isErrorHarga && imageUri != null) {

                        listRokok.add(
                            Rokok(
                                nama = nama,
                                harga = harga,
                                gambar = imageUri.toString()
                            )
                        )

                        nama = ""
                        harga = ""
                        imageUri = null
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 16.dp)
            ) {
                Text("Simpan")
            }

            if (listRokok.isNotEmpty()) {

                listRokok.forEach { item ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {

                            Image(
                                painter = rememberAsyncImagePainter(item.gambar.toUri()),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                            )

                            Text("${item.nama} - Rp ${item.harga}")
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = {

                        val textShare = listRokok.joinToString("\n") {
                            "${it.nama} - Rp ${it.harga}"
                        }

                        val imageUris = ArrayList<Uri>()
                        listRokok.forEach {
                            imageUris.add(it.gambar.toUri())
                        }

                        val intent = Intent(Intent.ACTION_SEND_MULTIPLE)
                        intent.type = "image/*"
                        intent.putParcelableArrayListExtra(
                            Intent.EXTRA_STREAM,
                            imageUris
                        )
                        intent.putExtra(Intent.EXTRA_TEXT, textShare)

                        context.startActivity(
                            Intent.createChooser(intent, "Share via")
                        )
                    }) {
                        Text("Bagikan")
                    }
                }

            } else {
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND)
                        intent.type = "text/plain"
                        intent.putExtra(Intent.EXTRA_TEXT, "Belum ada data")

                        context.startActivity(
                            Intent.createChooser(intent, "Share via")
                        )
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Bagikan")
                }
            }
        }
    }
}
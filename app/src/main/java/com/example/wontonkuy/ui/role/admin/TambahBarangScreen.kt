package com.example.wontonkuy.ui.role.admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.ui.role.admin.Componen.InputTextField // Asumsikan ini adalah lokasi yang benar
import com.example.wontonkuy.util.saveImageToInternalStorage

@Composable
fun TambahBarangScreen(
    onAddBarang: (Barang) -> Unit
) {
    var namaBarang by remember { mutableStateOf("") }
    var deskripsiBarang by remember { mutableStateOf("") }
    var hargaBarang by remember { mutableStateOf("") }
    var kategoriBarang by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    var message by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFC107))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Masukan Barang",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Input "Masukan Paket" - Saya asumsikan ini adalah nama barang
                InputTextField(
                    value = namaBarang,
                    onValueChange = { namaBarang = it },
                    label = "Masukan Paket"
                )

                // Input "Nama makanan" - asumsikan deskripsi
                InputTextField(
                    value = deskripsiBarang,
                    onValueChange = { deskripsiBarang = it },
                    label = "Nama makanan"
                )

                // Input "Harga"
                InputTextField(
                    value = hargaBarang,
                    onValueChange = { hargaBarang = it },
                    label = "Harga"
                )

                // Input "Kategori"
                InputTextField(
                    value = kategoriBarang,
                    onValueChange = { kategoriBarang = it },
                    label = "Kategori"
                )

                // Placeholder untuk upload gambar
                Text("Upload gambar", style = MaterialTheme.typography.bodyLarge)
                OutlinedButton(onClick = { imagePickerLauncher.launch("image/*") }) {
                    Text("Pilih gambar")
                }

                imageUri?.let {
                    Image(
                        painter = rememberAsyncImagePainter(it),
                        contentDescription = "Gambar yang dipilih",
                        modifier = Modifier.size(128.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val harga = hargaBarang.toDoubleOrNull()
                val savedImageUri = imageUri?.let { uri ->
                    saveImageToInternalStorage(context, uri)
                }
                if (namaBarang.isNotBlank() && harga != null && savedImageUri != null) {
                    val newBarang = Barang(
                        nama = namaBarang,
                        deskripsi = deskripsiBarang,
                        kategori = kategoriBarang,
                        harga = harga,
                        imageUri = savedImageUri.toString()
                    )
                    onAddBarang(newBarang)
                    message = "Barang berhasil ditambahkan!"
                    namaBarang = ""
                    deskripsiBarang = ""
                    hargaBarang = ""
                    kategoriBarang = ""
                    imageUri = null
                } else {
                    message = "Input tidak valid. Pastikan nama, harga, dan gambar terisi dengan benar."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935))
        ) {
            Text("Tambah Barang")
        }

        message?.let {
            Text(
                text = it,
                color = if (it.contains("berhasil")) Color.Green else Color.Red,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
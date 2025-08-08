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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.ui.role.admin.Componen.InputTextField
import com.example.wontonkuy.util.saveImageToInternalStorage
import com.example.wontonkuy.util.toRupiah

@Composable
fun EditBarangScreen(
    barang: Barang,
    onEditBarang: (Barang) -> Unit,
    onCancel: () -> Unit
) {
    var namaBarang by remember { mutableStateOf(barang.nama) }
    var deskripsiBarang by remember { mutableStateOf(barang.deskripsi) }
    var hargaBarang by remember { mutableStateOf(barang.harga.toString()) }
    var kategoriBarang by remember { mutableStateOf(barang.kategori) }
    var imageUri by remember { mutableStateOf(barang.imageUri?.let { Uri.parse(it) }) }

    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFC107))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Edit Barang",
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
                InputTextField(
                    value = namaBarang,
                    onValueChange = { namaBarang = it },
                    label = "Nama Barang"
                )
                InputTextField(
                    value = deskripsiBarang,
                    onValueChange = { deskripsiBarang = it },
                    label = "Deskripsi"
                )
                InputTextField(
                    value = hargaBarang,
                    onValueChange = { hargaBarang = it },
                    label = "Harga"
                )
                InputTextField(
                    value = kategoriBarang,
                    onValueChange = { kategoriBarang = it },
                    label = "Kategori"
                )


                Text("Ganti gambar", style = MaterialTheme.typography.bodyLarge)
                OutlinedButton(onClick = { imagePickerLauncher.launch("image/*") }) {
                    Text("Pilih gambar baru")
                }

                imageUri?.let {
                    Image(
                        painter = rememberAsyncImagePainter(it),
                        contentDescription = "Gambar yang dipilih",
                        modifier = Modifier.size(128.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = onCancel) {
                Text("Batal")
            }
            Button(
                onClick = {
                    val harga = hargaBarang.toDoubleOrNull()
                    if (namaBarang.isNotBlank() && harga != null) {
                        val updatedBarang = barang.copy(
                            nama = namaBarang,
                            deskripsi = deskripsiBarang,
                            harga = harga,
                            kategori = kategoriBarang, // Perbarui kategori
                            imageUri = imageUri?.toString() // Perbarui URI gambar
                        )
                        onEditBarang(updatedBarang)
                    }
                }
            ) {
                Text("Simpan Perubahan")
            }
        }
    }
}
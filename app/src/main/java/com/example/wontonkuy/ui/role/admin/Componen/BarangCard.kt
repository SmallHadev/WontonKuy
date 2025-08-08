package com.example.wontonkuy.ui.role.admin.Componen

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.util.toRupiah

@Composable
fun BarangCard(
    barang: Barang,
    onEditClick: (Barang) -> Unit,
    onDeleteClick: (Barang) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE53935))
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            Image(
                painter = rememberAsyncImagePainter(model = Uri.parse(barang.imageUri)),
                contentDescription = "Gambar ${barang.nama}",
                modifier = Modifier.size(64.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(barang.nama, fontWeight = FontWeight.Bold, color = Color.White)
                Text(barang.deskripsi, color = Color.White)
                Text(barang.harga.toRupiah(), color = Color.White)
            }

            Row {
                IconButton(onClick = { onDeleteClick(barang) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.White)
                }
                IconButton(onClick = { onEditClick(barang) }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.White)
                }
            }
        }
    }
}
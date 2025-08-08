package com.example.wontonkuy.ui.role.admin.Componen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.wontonkuy.domain.model.Barang
import androidx.compose.foundation.lazy.items

@Composable
fun AdminBarangScreen(
    barangList: List<Barang>,
    onEditClick: (Barang) -> Unit,
    onDeleteClick: (Barang) -> Unit,

) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFC107))
    ) {
        Text(
            text = "DAFTAR BARANG",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(50.dp),
            fontWeight = FontWeight.Bold
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(barangList) { barang ->
                BarangCard(barang, onEditClick, onDeleteClick)
            }
        }
    }
}



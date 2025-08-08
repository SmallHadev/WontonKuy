package com.example.wontonkuy.ui.role.kasir.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.ui.role.kasir.componen.ProductCard

@Composable
fun ProductList(
    barangList: List<Barang>,
    onAddClick: (Barang) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(barangList) { barang ->
            ProductCard(barang = barang, onAddClick = { onAddClick(barang) })
        }
    }
}
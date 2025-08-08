package com.example.wontonkuy.ui.role.kasir

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.wontonkuy.domain.model.CartItem
import com.example.wontonkuy.ui.viewmodel.CartViewModel
import com.example.wontonkuy.util.toRupiah
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ShoppingCart // Import ini untuk ikon keranjang


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartViewModel: CartViewModel = viewModel(),
    onCheckoutClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val totalHarga = cartItems.sumOf { it.barang.harga * it.quantity }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pesanan", color = Color.Black) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White),
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.Black)
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.ShoppingCart,
                        contentDescription = "Keranjang",
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = totalHarga.toRupiah(),
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 16.dp)
                    )
                    IconButton(
                        onClick = onCheckoutClick,
                        modifier = Modifier.size(48.dp),
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Red, contentColor = Color.White)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Lanjutkan",
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF7C324)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (cartItems.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillParentMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Keranjang kosong")
                    }
                }
            } else {
                items(cartItems) { cartItem ->
                    CartItemCard(
                        cartItem = cartItem,
                        onAddQuantity = { cartViewModel.addItemToCart(cartItem.barang) },
                        onRemoveQuantity = { cartViewModel.removeItemFromCart(cartItem.barang) }
                    )
                }
            }
        }
    }
}

@Composable
fun CartItemCard(
    cartItem: CartItem,
    onAddQuantity: () -> Unit,
    onRemoveQuantity: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = Uri.parse(cartItem.barang.imageUri)),
                contentDescription = "Gambar ${cartItem.barang.nama}",
                modifier = Modifier
                    .size(64.dp)
                    .background(Color.Red),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(cartItem.barang.nama, fontWeight = FontWeight.Bold)
                Text(cartItem.barang.deskripsi)
                Text(cartItem.barang.harga.toRupiah())
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onRemoveQuantity) {
                    Icon(Icons.Default.Remove, contentDescription = "Kurangi", tint = Color.Black)
                }
                Text(cartItem.quantity.toString())
                IconButton(onClick = onAddQuantity) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah", tint = Color.Black)
                }
            }
        }
    }
}
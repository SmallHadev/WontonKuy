package com.example.wontonkuy.ui.role.kasir

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.wontonkuy.data.local.AppDatabase
import com.example.wontonkuy.data.repository.BarangRepository
import com.example.wontonkuy.ui.role.kasir.componen.KasirHeader
import com.example.wontonkuy.ui.role.kasir.components.BottomKasirBar
import com.example.wontonkuy.ui.role.kasir.components.CategoryFilter
import com.example.wontonkuy.ui.role.kasir.components.ProductList
import com.example.wontonkuy.ui.viewmodel.BarangViewModel
import com.example.wontonkuy.ui.viewmodel.BarangViewModelFactory
import com.example.wontonkuy.ui.viewmodel.CartViewModel

@Composable
fun KasirScreen(
    barangViewModel: BarangViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    onNavigateToCart: () -> Unit,
    onNavigateToCheckout: () -> Unit
) {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val barangViewModelLocal: BarangViewModel = viewModel(
        factory = BarangViewModelFactory(BarangRepository(db.barangDao()))
    )
    val barangList by barangViewModelLocal.barangList.collectAsStateWithLifecycle()
    val cartItems by cartViewModel.cartItems.collectAsStateWithLifecycle()
    val totalItemsInCart = cartItems.sumOf { it.quantity }

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("ALL") }

    LaunchedEffect(Unit) {
        barangViewModelLocal.loadBarang()
    }

    Scaffold(
        bottomBar = {
            BottomKasirBar(
                totalItemsInCart = totalItemsInCart,
                onCartClick = onNavigateToCart,
                onCheckoutClick = onNavigateToCheckout
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7C324))
                .padding(innerPadding)
        ) {
            // Header Promo dan Search
            KasirHeader(
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it }
            )

            // Filter Kategori
            CategoryFilter(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )

            // Daftar Produk
            val filteredBarang = remember(barangList, searchQuery, selectedCategory) {
                barangList.filter { barang ->
                    val matchesSearch = barang.nama.contains(searchQuery, ignoreCase = true) ||
                            barang.deskripsi.contains(searchQuery, ignoreCase = true)

                    val matchesCategory = if (selectedCategory == "ALL") {
                        true
                    } else {
                        // Memfilter berdasarkan properti 'kategori' yang baru
                        barang.kategori.equals(selectedCategory, ignoreCase = true)
                    }

                    matchesSearch && matchesCategory
                }
            }

            ProductList(
                barangList = filteredBarang,
                onAddClick = { barang -> cartViewModel.addItemToCart(barang) }
            )
        }
    }
}
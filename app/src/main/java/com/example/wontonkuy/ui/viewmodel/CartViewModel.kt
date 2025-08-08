package com.example.wontonkuy.ui.viewmodel


import androidx.lifecycle.ViewModel
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.domain.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    fun addItemToCart(barang: Barang) {
        val currentItems = _cartItems.value
        val existingItem = currentItems.find { it.barang.id == barang.id }

        if (existingItem != null) {
            existingItem.quantity++
            _cartItems.update { currentItems }
        } else {
            _cartItems.update { it + CartItem(barang = barang, quantity = 1) }
        }
    }

    fun removeItemFromCart(barang: Barang) {
        _cartItems.update { currentItems ->
            currentItems.mapNotNull { item ->
                if (item.barang.id == barang.id) {
                    if (item.quantity > 1) {
                        item.copy(quantity = item.quantity - 1)
                    } else {
                        null // Hapus item jika kuantitasnya 1
                    }
                } else {
                    item
                }
            }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}
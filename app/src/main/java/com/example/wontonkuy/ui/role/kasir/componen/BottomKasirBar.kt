package com.example.wontonkuy.ui.role.kasir.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BottomKasirBar(
    totalItemsInCart: Int,
    onCartClick: () -> Unit,
    onCheckoutClick: () -> Unit
) {
    BottomAppBar(
        containerColor = Color.Red,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                IconButton(onClick = onCartClick) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Keranjang", tint = Color.White)
                }
                if (totalItemsInCart > 0) {
                    Badge(
                        modifier = Modifier.offset(x = 12.dp, y = 8.dp)
                    ) {
                        Text(totalItemsInCart.toString())
                    }
                }
            }
            IconButton(onClick = onCheckoutClick) {
                Icon(Icons.Default.ArrowForward, contentDescription = "Checkout", tint = Color.White)
            }
        }
    }
}
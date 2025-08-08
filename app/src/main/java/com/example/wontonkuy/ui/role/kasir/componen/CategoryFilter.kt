package com.example.wontonkuy.ui.role.kasir.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CategoryFilter(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    val categories = listOf("ALL", "Promo", "MieWon", "Wonton", "Minuman")
    val firstRowCategories = categories.take(3) // Ambil 3 kategori pertama
    val secondRowCategories = categories.drop(3) // Ambil sisanya

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        // Baris pertama (kategori ALL, Promo, MieWon)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            firstRowCategories.forEach { category ->
                Button(
                    onClick = { onCategorySelected(category) },
                    modifier = Modifier.weight(1f), //buat lebar
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == category) Color.Red else Color.LightGray,
                        contentColor = if (selectedCategory == category) Color.White else Color.Black
                    ),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    Text(category)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Baris kedua (kategori Wonton, Minuman)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            secondRowCategories.forEach { category ->
                Button(
                    onClick = { onCategorySelected(category) },
                    modifier = Modifier.weight(1f), // buat lebarnya
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == category) Color.Red else Color.LightGray,
                        contentColor = if (selectedCategory == category) Color.White else Color.Black
                    ),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    Text(category)
                }
            }
        }
    }
}
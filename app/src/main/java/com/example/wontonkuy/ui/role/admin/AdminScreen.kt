package com.example.wontonkuy.ui.role.admin

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import com.example.wontonkuy.ui.role.admin.Componen.BottomNavBar
import com.example.wontonkuy.ui.role.admin.Componen.NavItem
import com.example.wontonkuy.ui.viewmodel.BarangViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wontonkuy.domain.model.Barang
import com.example.wontonkuy.ui.role.admin.Componen.AdminBarangScreen

@Composable
fun AdminScreen(barangViewModel: BarangViewModel) {
    var currentScreen by remember { mutableStateOf("list") }
    var barangToEdit by remember { mutableStateOf<Barang?>(null) }

    val barangList by barangViewModel.barangList.collectAsStateWithLifecycle()

    val navItems = listOf(
        NavItem("List", Icons.Default.List, "list"),
        NavItem("Tambah", Icons.Default.Add, "tambah")
    )

    LaunchedEffect(Unit) {
        barangViewModel.loadBarang()
    }

    Scaffold(
        bottomBar = {
            BottomNavBar(
                items = navItems,
                currentRoute = currentScreen,
                onItemSelected = { selected -> currentScreen = selected.route }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "list" -> {
                    AdminBarangScreen(
                        barangList = barangList,
                        onEditClick = { barang ->
                            barangToEdit = barang
                            currentScreen = "edit"
                        },
                        onDeleteClick = { barangViewModel.deleteBarang(it) }
                    )
                }
                "tambah" -> TambahBarangScreen(
                    onAddBarang = { newBarang ->
                        barangViewModel.addBarang(newBarang)
                        currentScreen = "list"
                    }
                )
                "edit" -> {
                    barangToEdit?.let { barang ->
                        EditBarangScreen(
                            barang = barang,
                            onEditBarang = { updatedBarang ->
                                barangViewModel.updateBarang(updatedBarang)
                                barangToEdit = null
                                currentScreen = "list"
                            },
                            onCancel = {
                                barangToEdit = null
                                currentScreen = "list"
                            }
                        )
                    }
                }
            }
        }
    }
}
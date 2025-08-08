package com.example.wontonkuy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wontonkuy.data.repository.BarangRepository
import com.example.wontonkuy.domain.model.Barang
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BarangViewModel(private val repo: BarangRepository) : ViewModel() {
    private val _barangList = MutableStateFlow<List<Barang>>(emptyList())
    val barangList: StateFlow<List<Barang>> get() = _barangList

    fun loadBarang() {
        viewModelScope.launch {
            repo.getAllBarang().collect { _barangList.value = it }
        }
    }

    fun addBarang(barang: Barang) = viewModelScope.launch {
        repo.insert(barang)
    }

    fun deleteBarang(barang: Barang) = viewModelScope.launch {
        repo.delete(barang)
    }

    fun updateBarang(barang: Barang) = viewModelScope.launch {
        repo.update(barang)
    }
}
package com.example.wontonkuy.data.repository

import com.example.wontonkuy.data.local.Dao.BarangDao
import com.example.wontonkuy.data.local.Dao.UserDao
import com.example.wontonkuy.domain.model.User
import com.example.wontonkuy.domain.model.Barang
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User): Long {
        return withContext(Dispatchers.IO) {
            userDao.insertUser(user)
        }
    }

    suspend fun loginUser(username: String, password: String): User? {
        return withContext(Dispatchers.IO) {
            userDao.getUserByUsernameAndPassword(username, password)
        }
    }

    suspend fun isUsernameExists(username: String): Boolean {
        return withContext(Dispatchers.IO) {
            userDao.getUserByUsername(username) != null
        }
    }
}

class BarangRepository(private val dao: BarangDao) {
    suspend fun insert(barang: Barang) = dao.insert(barang)
    suspend fun update(barang: Barang) = dao.update(barang)
    suspend fun delete(barang: Barang) = dao.delete(barang)
    fun getAllBarang(): Flow<List<Barang>> = dao.getAllBarang()
}

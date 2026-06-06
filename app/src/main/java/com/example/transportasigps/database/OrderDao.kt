package com.example.transportasigps.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface OrderDao {
    @Insert
    suspend fun insertOrder(order: OrderEntity)

    @Query("SELECT * FROM orders")
    suspend fun getAllOrders(): List<OrderEntity>

    // Tambahan: fungsi hapus berdasarkan object OrderEntity
    @Delete
    suspend fun deleteOrder(order: OrderEntity)
}
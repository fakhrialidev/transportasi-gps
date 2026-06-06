package com.example.transportasigps.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pickup: String,
    val destination: String,
    val price: String,
    val vehicleType: String // "Motor" atau "Mobil"
)
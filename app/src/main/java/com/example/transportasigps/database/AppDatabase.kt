package com.example.transportasigps.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

// Version dinaikkan ke 2 karena ada kolom baru (vehicleType)
@Database(entities = [OrderEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Migration dari versi 1 ke 2 — tambah kolom vehicleType
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "ALTER TABLE orders ADD COLUMN vehicleType TEXT NOT NULL DEFAULT 'Mobil'"
                )
            }
        }

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "transport_db"
                )
                    .addMigrations(MIGRATION_1_2) // Daftarkan migration
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
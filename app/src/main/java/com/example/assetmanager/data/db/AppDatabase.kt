package com.example.assetmanager.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.assetmanager.data.model.*

@Database(
    entities = [Equipment::class, Software::class, EquipmentMove::class, RepairRequest::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun equipmentDao(): EquipmentDao
    abstract fun softwareDao(): SoftwareDao
    abstract fun moveDao(): MoveDao
    abstract fun repairRequestDao(): RepairRequestDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "asset_manager.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
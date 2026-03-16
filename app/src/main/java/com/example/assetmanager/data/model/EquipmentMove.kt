package com.example.assetmanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "equipment_moves")
data class EquipmentMove(
    @PrimaryKey val id: String = "",
    val equipmentId: String = "",
    val fromLocation: String = "",
    val toLocation: String = "",
    val movedBy: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
package com.example.assetmanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repair_requests")
data class RepairRequest(
    @PrimaryKey val id: String = "",
    val equipmentId: String = "",
    val description: String = "",
    val reporterName: String = "",
    val status: String = "ожидание",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
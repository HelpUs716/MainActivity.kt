package com.example.assetmanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "equipment")
data class Equipment(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val type: String = "",
    val model: String = "",
    val serialNumber: String = "",
    val cpu: String = "",
    val ramGb: Int = 0,
    val storageGb: Int = 0,
    val location: String = "Не указано",
    val status: String = "в использовании"
)
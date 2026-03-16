package com.example.assetmanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "software")
data class Software(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val version: String = "",
    val licenseKey: String = "",
    val licenseExpiryDate: Long = 0L,
    val totalLicenses: Int = 1,
    val usedLicenses: Int = 0,
    val equipmentId: String? = null
)
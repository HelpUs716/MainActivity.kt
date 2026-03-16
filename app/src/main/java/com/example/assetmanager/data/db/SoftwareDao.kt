package com.example.assetmanager.data.db

import androidx.room.*
import com.example.assetmanager.data.model.Software
import kotlinx.coroutines.flow.Flow

@Dao
interface SoftwareDao {
    @Query("SELECT * FROM software ORDER BY name ASC")
    fun getAll(): Flow<List<Software>>

    @Query("SELECT * FROM software WHERE id = :id")
    suspend fun findById(id: String): Software?

    @Query("SELECT * FROM software WHERE equipmentId = :equipmentId ORDER BY name ASC")
    fun getByEquipmentId(equipmentId: String): Flow<List<Software>>

    @Query("SELECT * FROM software WHERE licenseExpiryDate > 0 AND licenseExpiryDate < :timestamp")
    fun getExpiringLicenses(timestamp: Long): Flow<List<Software>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(software: Software)

    @Update
    suspend fun update(software: Software)

    @Delete
    suspend fun delete(software: Software)
}
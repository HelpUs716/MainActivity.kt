package com.example.assetmanager.data.db

import androidx.room.*
import com.example.assetmanager.data.model.Equipment
import kotlinx.coroutines.flow.Flow

@Dao
interface EquipmentDao {
    @Query("SELECT * FROM equipment ORDER BY name ASC")
    fun getAll(): Flow<List<Equipment>>

    @Query("SELECT * FROM equipment WHERE id = :id")
    suspend fun findById(id: String): Equipment?

    @Query("SELECT * FROM equipment WHERE type = :type ORDER BY name ASC")
    fun getByType(type: String): Flow<List<Equipment>>

    @Query("SELECT * FROM equipment WHERE status = :status ORDER BY name ASC")
    fun getByStatus(status: String): Flow<List<Equipment>>

    @Query("SELECT COUNT(*) FROM equipment")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(equipment: Equipment)

    @Update
    suspend fun update(equipment: Equipment)

    @Delete
    suspend fun delete(equipment: Equipment)
}
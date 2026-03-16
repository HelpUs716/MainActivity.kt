package com.example.assetmanager.data.db

import androidx.room.*
import com.example.assetmanager.data.model.EquipmentMove
import kotlinx.coroutines.flow.Flow

@Dao
interface MoveDao {
    @Query("SELECT * FROM equipment_moves ORDER BY timestamp DESC")
    fun getAll(): Flow<List<EquipmentMove>>

    @Query("SELECT * FROM equipment_moves WHERE equipmentId = :equipmentId ORDER BY timestamp DESC")
    fun getByEquipmentId(equipmentId: String): Flow<List<EquipmentMove>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(move: EquipmentMove)

    @Delete
    suspend fun delete(move: EquipmentMove)
}
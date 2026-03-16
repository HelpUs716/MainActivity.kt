package com.example.assetmanager.data.db

import androidx.room.*
import com.example.assetmanager.data.model.RepairRequest
import kotlinx.coroutines.flow.Flow

@Dao
interface RepairRequestDao {
    @Query("SELECT * FROM repair_requests ORDER BY createdAt DESC")
    fun getAll(): Flow<List<RepairRequest>>

    @Query("SELECT * FROM repair_requests WHERE id = :id")
    suspend fun findById(id: String): RepairRequest?

    @Query("SELECT * FROM repair_requests WHERE status = :status ORDER BY createdAt DESC")
    fun getByStatus(status: String): Flow<List<RepairRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(repairRequest: RepairRequest)

    @Update
    suspend fun update(repairRequest: RepairRequest)

    @Delete
    suspend fun delete(repairRequest: RepairRequest)
}
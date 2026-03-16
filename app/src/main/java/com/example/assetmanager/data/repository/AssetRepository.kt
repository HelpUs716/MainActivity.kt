package com.example.assetmanager.data.repository

import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.*
import kotlinx.coroutines.flow.Flow

class AssetRepository private constructor(private val db: AppDatabase) {


    val allEquipment: Flow<List<Equipment>> = db.equipmentDao().getAll()
    suspend fun insertEquipment(equipment: Equipment) = db.equipmentDao().insert(equipment)
    suspend fun updateEquipment(equipment: Equipment) = db.equipmentDao().update(equipment)
    suspend fun deleteEquipment(equipment: Equipment) = db.equipmentDao().delete(equipment)

    val allSoftware: Flow<List<Software>> = db.softwareDao().getAll()
    suspend fun insertSoftware(software: Software) = db.softwareDao().insert(software)
    fun getExpiringLicenses(timestamp: Long): Flow<List<Software>> = db.softwareDao().getExpiringLicenses(timestamp)


    val allMoves: Flow<List<EquipmentMove>> = db.moveDao().getAll()
    suspend fun insertMove(move: EquipmentMove) = db.moveDao().insert(move)
    suspend fun deleteMove(move: EquipmentMove) = db.moveDao().delete(move)
    fun getMovesByEquipmentId(equipmentId: String): Flow<List<EquipmentMove>> = db.moveDao().getByEquipmentId(equipmentId)


    val allRepairs: Flow<List<RepairRequest>> = db.repairRequestDao().getAll()
    suspend fun insertRepair(repair: RepairRequest) = db.repairRequestDao().insert(repair)
    suspend fun updateRepair(repair: RepairRequest) = db.repairRequestDao().update(repair)
    suspend fun deleteRepair(repair: RepairRequest) = db.repairRequestDao().delete(repair)
    suspend fun getRepairById(id: String): RepairRequest? = db.repairRequestDao().findById(id)
    fun getRepairsByStatus(status: String): Flow<List<RepairRequest>> = db.repairRequestDao().getByStatus(status)

    companion object {
        @Volatile
        private var instance: AssetRepository? = null

        fun getInstance(db: AppDatabase): AssetRepository {
            return instance ?: synchronized(this) {
                AssetRepository(db).also { instance = it }
            }
        }
    }
}
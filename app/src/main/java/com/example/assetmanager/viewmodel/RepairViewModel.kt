package com.example.assetmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.RepairRequest
import com.example.assetmanager.data.repository.AssetRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class RepairViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AssetRepository

    init {
        val db = AppDatabase.getInstance(application)
        repository = AssetRepository.getInstance(db)
    }

    val repairsList: StateFlow<List<RepairRequest>> = repository.allRepairs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createRepairRequest(
        equipmentId: String,
        description: String,
        reporterName: String
    ) {
        val repair = RepairRequest(
            id = UUID.randomUUID().toString(),
            equipmentId = equipmentId,
            description = description,
            reporterName = reporterName,
            status = "ожидание",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.insertRepair(repair)
        }
    }

    fun updateRepairStatus(repairId: String, newStatus: String) {
        viewModelScope.launch {
            val repair = repository.getRepairById(repairId)
            if (repair != null) {
                val updated = repair.copy(
                    status = newStatus,
                    updatedAt = System.currentTimeMillis()
                )
                repository.updateRepair(updated)
            }
        }
    }

    fun updateRepair(repair: RepairRequest) {
        viewModelScope.launch {
            repository.updateRepair(repair)
        }
    }

    fun deleteRepair(repair: RepairRequest) {
        viewModelScope.launch {
            repository.deleteRepair(repair)
        }
    }
}
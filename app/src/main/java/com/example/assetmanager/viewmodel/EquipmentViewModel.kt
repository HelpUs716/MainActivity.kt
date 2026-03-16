package com.example.assetmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.Equipment
import com.example.assetmanager.data.repository.AssetRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class EquipmentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AssetRepository

    init {
        val db = AppDatabase.getInstance(application)
        repository = AssetRepository.getInstance(db)
    }

    val equipmentList: StateFlow<List<Equipment>> = repository.allEquipment
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addEquipment(
        name: String,
        type: String,
        model: String,
        serialNumber: String,
        cpu: String,
        ramGb: Int,
        storageGb: Int,
        location: String,
        status: String
    ) {
        val equipment = Equipment(
            id = UUID.randomUUID().toString(),
            name = name,
            type = type,
            model = model,
            serialNumber = serialNumber,
            cpu = cpu,
            ramGb = ramGb,
            storageGb = storageGb,
            location = location,
            status = status
        )
        viewModelScope.launch {
            repository.insertEquipment(equipment)
        }
    }

    fun updateEquipment(equipment: Equipment) {
        viewModelScope.launch {
            repository.updateEquipment(equipment)
        }
    }

    fun deleteEquipment(equipment: Equipment) {
        viewModelScope.launch {
            repository.deleteEquipment(equipment)
        }
    }
}
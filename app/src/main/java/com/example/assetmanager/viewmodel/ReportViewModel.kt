package com.example.assetmanager.viewmodel

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.Equipment
import com.example.assetmanager.data.model.Software
import com.example.assetmanager.data.repository.AssetRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ReportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AssetRepository

    init {
        val db = AppDatabase.getInstance(application)
        repository = AssetRepository.getInstance(db)
    }


    val equipmentList: StateFlow<List<Equipment>> = repository.allEquipment
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val equipmentCount: StateFlow<Int> = equipmentList
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)


    val softwareList: StateFlow<List<Software>> = repository.allSoftware
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val softwareCount: StateFlow<Int> = softwareList
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    private val _equipmentByType = mutableStateOf<Map<String, Int>>(emptyMap())
    val equipmentByType: State<Map<String, Int>> = _equipmentByType

    private val _equipmentByStatus = mutableStateOf<Map<String, Int>>(emptyMap())
    val equipmentByStatus: State<Map<String, Int>> = _equipmentByStatus

    private val _equipmentByLocation = mutableStateOf<Map<String, Int>>(emptyMap())
    val equipmentByLocation: State<Map<String, Int>> = _equipmentByLocation

    init {
        viewModelScope.launch {
            equipmentList.collect { equipment ->
                updateAnalytics(equipment)
            }
        }
    }

    private fun updateAnalytics(equipment: List<Equipment>) {
        _equipmentByType.value = equipment
            .groupBy { it.type.ifEmpty { "Не указан" } }
            .mapValues { it.value.size }

        _equipmentByStatus.value = equipment
            .groupBy { it.status.ifEmpty { "Не указан" } }
            .mapValues { it.value.size }

        _equipmentByLocation.value = equipment
            .groupBy { it.location.ifEmpty { "Не указано" } }
            .mapValues { it.value.size }
    }

    fun getExpiringLicenses(days: Int = 7): StateFlow<List<Software>> {
        val timestamp = System.currentTimeMillis() + days * 24 * 60 * 60 * 1000L
        return repository.getExpiringLicenses(timestamp)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }
}
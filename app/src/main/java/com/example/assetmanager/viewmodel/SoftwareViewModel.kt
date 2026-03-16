package com.example.assetmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.Software
import com.example.assetmanager.data.repository.AssetRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class SoftwareViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AssetRepository

    init {
        val db = AppDatabase.getInstance(application)
        repository = AssetRepository.getInstance(db)
    }

    val softwareList: StateFlow<List<Software>> = repository.allSoftware
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getExpiringLicenses(days: Int = 7): StateFlow<List<Software>> {
        val timestamp = System.currentTimeMillis() + days * 24 * 60 * 60 * 1000L
        return repository.getExpiringLicenses(timestamp)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    }

    fun addSoftware(
        name: String,
        version: String,
        licenseKey: String,
        licenseExpiryDate: Long,
        totalLicenses: Int,
        usedLicenses: Int,
        equipmentId: String? = null
    ) {
        val software = Software(
            id = UUID.randomUUID().toString(),
            name = name,
            version = version,
            licenseKey = licenseKey,
            licenseExpiryDate = licenseExpiryDate,
            totalLicenses = totalLicenses,
            usedLicenses = usedLicenses,
            equipmentId = equipmentId
        )
        viewModelScope.launch {
            repository.insertSoftware(software)
        }
    }
}
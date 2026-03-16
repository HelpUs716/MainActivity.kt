package com.example.assetmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetmanager.data.db.AppDatabase
import com.example.assetmanager.data.model.EquipmentMove
import com.example.assetmanager.data.repository.AssetRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class MoveViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AssetRepository

    init {
        val db = AppDatabase.getInstance(application)
        repository = AssetRepository.getInstance(db)
    }

    val movesList: StateFlow<List<EquipmentMove>> = repository.allMoves
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun recordMove(
        equipmentId: String,
        fromLocation: String,
        toLocation: String,
        movedBy: String
    ) {
        val move = EquipmentMove(
            id = UUID.randomUUID().toString(),
            equipmentId = equipmentId,
            fromLocation = fromLocation,
            toLocation = toLocation,
            movedBy = movedBy,
            timestamp = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.insertMove(move)
        }
    }

    fun deleteMove(move: EquipmentMove) {
        viewModelScope.launch {
            repository.deleteMove(move)
        }
    }
}
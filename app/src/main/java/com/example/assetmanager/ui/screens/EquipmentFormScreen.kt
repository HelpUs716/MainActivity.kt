package com.example.assetmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assetmanager.data.model.Equipment
import com.example.assetmanager.viewmodel.EquipmentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EquipmentFormScreen(
    equipment: Equipment? = null,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    viewModel: EquipmentViewModel = viewModel()
) {
    var name by remember { mutableStateOf(equipment?.name ?: "") }
    var type by remember { mutableStateOf(equipment?.type ?: "") }
    var model by remember { mutableStateOf(equipment?.model ?: "") }
    var serialNumber by remember { mutableStateOf(equipment?.serialNumber ?: "") }
    var cpu by remember { mutableStateOf(equipment?.cpu ?: "") }
    var ramGb by remember { mutableStateOf(equipment?.ramGb?.toString() ?: "0") }
    var storageGb by remember { mutableStateOf(equipment?.storageGb?.toString() ?: "0") }
    var location by remember { mutableStateOf(equipment?.location ?: "") }
    var status by remember { mutableStateOf(equipment?.status ?: "в использовании") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (equipment == null) "Добавить оборудование" else "Редактировать") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val ram = ramGb.toIntOrNull() ?: 0
                            val storage = storageGb.toIntOrNull() ?: 0

                            if (equipment == null) {
                                viewModel.addEquipment(
                                    name, type, model, serialNumber,
                                    cpu, ram, storage, location, status
                                )
                            } else {
                                val updated = equipment.copy(
                                    name = name,
                                    type = type,
                                    model = model,
                                    serialNumber = serialNumber,
                                    cpu = cpu,
                                    ramGb = ram,
                                    storageGb = storage,
                                    location = location,
                                    status = status
                                )
                                viewModel.updateEquipment(updated)
                            }
                            onSave()
                        }
                    ) {
                        Icon(Icons.Default.Save, contentDescription = "Сохранить")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Название") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = type,
                onValueChange = { type = it },
                label = { Text("Тип") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = serialNumber,
                onValueChange = { serialNumber = it },
                label = { Text("Серийный номер") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Местоположение") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = model,
                onValueChange = { model = it },
                label = { Text("Модель") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = cpu,
                onValueChange = { cpu = it },
                label = { Text("Процессор") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = ramGb,
                    onValueChange = { ramGb = it },
                    label = { Text("RAM (ГБ)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                OutlinedTextField(
                    value = storageGb,
                    onValueChange = { storageGb = it },
                    label = { Text("Storage (ГБ)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Местоположение") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = status,
                onValueChange = { status = it },
                label = { Text("Статус") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val ram = ramGb.toIntOrNull() ?: 0
                    val storage = storageGb.toIntOrNull() ?: 0

                    if (equipment == null) {
                        viewModel.addEquipment(
                            name, type, model, serialNumber,
                            cpu, ram, storage, location, status
                        )
                    } else {
                        val updated = equipment.copy(
                            name = name,
                            type = type,
                            model = model,
                            serialNumber = serialNumber,
                            cpu = cpu,
                            ramGb = ram,
                            storageGb = storage,
                            location = location,
                            status = status
                        )
                        viewModel.updateEquipment(updated)
                    }
                    onSave()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (equipment == null) "Добавить" else "Сохранить")
            }
        }
    }
}
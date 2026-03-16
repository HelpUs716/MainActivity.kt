package com.example.assetmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assetmanager.data.model.RepairRequest
import com.example.assetmanager.viewmodel.RepairViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepairFormScreen(
    repair: RepairRequest? = null,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    viewModel: RepairViewModel = viewModel()
) {
    var equipmentId by remember { mutableStateOf(repair?.equipmentId ?: "") }
    var description by remember { mutableStateOf(repair?.description ?: "") }
    var reporterName by remember { mutableStateOf(repair?.reporterName ?: "") }
    var status by remember { mutableStateOf(repair?.status ?: "ожидание") }

    var statusExpanded by remember { mutableStateOf(false) }

    val statuses = listOf("ожидание", "в работе", "выполнено")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (repair == null) "Новая заявка" else "Редактировать заявку") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    if (repair == null) {
                        IconButton(onClick = {
                            viewModel.createRepairRequest(
                                equipmentId = equipmentId,
                                description = description,
                                reporterName = reporterName
                            )
                            onSave()
                        }) {
                            Icon(Icons.Default.Save, contentDescription = "Создать")
                        }
                    } else {
                        IconButton(onClick = {
                            val updated = repair.copy(
                                equipmentId = equipmentId,
                                description = description,
                                reporterName = reporterName,
                                status = status
                            )
                            viewModel.updateRepair(updated)
                            onSave()
                        }) {
                            Icon(Icons.Default.Save, contentDescription = "Сохранить")
                        }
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
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = equipmentId,
                onValueChange = { equipmentId = it },
                label = { Text("ID оборудования *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = reporterName,
                onValueChange = { reporterName = it },
                label = { Text("ФИО заявителя *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Описание проблемы *") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
                maxLines = 8
            )
            Spacer(modifier = Modifier.height(12.dp))

            if (repair != null) {
                ExposedDropdownMenuBox(
                    expanded = statusExpanded,
                    onExpandedChange = { statusExpanded = !statusExpanded }
                ) {
                    OutlinedTextField(
                        value = status,
                        onValueChange = {},
                        label = { Text("Статус") },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = statusExpanded)
                        }
                    )
                    ExposedDropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = { statusExpanded = false }
                    ) {
                        statuses.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    status = item
                                    statusExpanded = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Text(
                "Поля, отмеченные *, обязательны для заполнения",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
package com.example.assetmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assetmanager.data.model.Software
import com.example.assetmanager.viewmodel.SoftwareViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SoftwareFormScreen(
    software: Software? = null,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    viewModel: SoftwareViewModel = viewModel()
) {
    var name by remember { mutableStateOf(software?.name ?: "") }
    var version by remember { mutableStateOf(software?.version ?: "") }
    var licenseKey by remember { mutableStateOf(software?.licenseKey ?: "") }
    var totalLicenses by remember { mutableStateOf(software?.totalLicenses?.toString() ?: "1") }
    var usedLicenses by remember { mutableStateOf(software?.usedLicenses?.toString() ?: "0") }
    var equipmentId by remember { mutableStateOf(software?.equipmentId ?: null) }

    var showDatePicker by remember { mutableStateOf(false) }
    var expiryDateMillis by remember {
        mutableStateOf(software?.licenseExpiryDate ?: 0L)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (software == null) "Добавить ПО" else "Редактировать ПО") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val total = totalLicenses.toIntOrNull() ?: 1
                        val used = usedLicenses.toIntOrNull() ?: 0

                        viewModel.addSoftware(
                            name = name,
                            version = version,
                            licenseKey = licenseKey,
                            licenseExpiryDate = expiryDateMillis,
                            totalLicenses = total,
                            usedLicenses = used,
                            equipmentId = equipmentId
                        )
                        onSave()
                    }) {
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
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Название *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = version,
                onValueChange = { version = it },
                label = { Text("Версия") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = licenseKey,
                onValueChange = { licenseKey = it },
                label = { Text("Ключ лицензии") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Выбор даты окончания лицензии
            OutlinedTextField(
                value = if (expiryDateMillis > 0) {
                    SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date(expiryDateMillis))
                } else {
                    ""
                },
                onValueChange = {},
                label = { Text("Дата окончания лицензии") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Выбрать дату")
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = totalLicenses,
                    onValueChange = { totalLicenses = it },
                    label = { Text("Всего лицензий") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                OutlinedTextField(
                    value = usedLicenses,
                    onValueChange = { usedLicenses = it },
                    label = { Text("Использовано") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Поля, отмеченные *, обязательны для заполнения",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    // DatePickerDialog (упрощённый - в реальном приложении использовать полноценный)
    if (showDatePicker) {
        DatePickerDialogSample(
            onDateSelected = { date ->
                expiryDateMillis = date.time
                showDatePicker = false
            },
            onDismiss = { showDatePicker = false }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialogSample(
    onDateSelected: (Date) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Выберите дату") },
        confirmButton = {
            Button(onClick = {
                datePickerState.selectedDateMillis?.let { millis ->
                    onDateSelected(Date(millis))
                }
                onDismiss()
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },
        text = {
            DatePicker(state = datePickerState)
        }
    )
}
package com.example.assetmanager.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assetmanager.data.model.Software
import com.example.assetmanager.utils.DateUtils
import com.example.assetmanager.viewmodel.SoftwareViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SoftwareListScreen(
    onAddClick: () -> Unit,
    onEditClick: (Software) -> Unit,
    onBackClick: () -> Unit,
    viewModel: SoftwareViewModel = viewModel()
) {
    val softwareList by viewModel.softwareList.collectAsState()
    val expiringLicenses by viewModel.getExpiringLicenses(7).collectAsState()

    var showExpiringOnly by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Программное обеспечение") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = onAddClick) {
                        Icon(Icons.Default.Add, contentDescription = "Добавить")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Статистика
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Всего ПО:", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                softwareList.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Истекает (< 7 дней):", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                expiringLicenses.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (expiringLicenses.isNotEmpty()) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Фильтр
            FilterChip(
                selected = showExpiringOnly,
                onClick = { showExpiringOnly = !showExpiringOnly },
                label = { Text("Только истекающие") },
                leadingIcon = {
                    if (showExpiringOnly) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Список ПО
            val displayList = if (showExpiringOnly) expiringLicenses else softwareList

            if (displayList.isEmpty()) {
                EmptyState(
                    if (showExpiringOnly) "Нет ПО с истекающими лицензиями" else "Нет программного обеспечения"
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(displayList) { software ->
                        SoftwareCard(
                            software = software,
                            onClick = { onEditClick(software) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SoftwareCard(software: Software, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = software.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    if (software.version.isNotEmpty()) {
                        Text(
                            "Версия: ${software.version}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    if (software.licenseKey.isNotEmpty()) {
                        Text(
                            "Лицензия: ${software.licenseKey.take(8)}...",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                if (software.licenseExpiryDate > 0) {
                    val daysLeft = ((software.licenseExpiryDate - System.currentTimeMillis()) / (24 * 60 * 60 * 1000)).toInt()
                    if (daysLeft < 7) {
                        Surface(
                            color = MaterialTheme.colorScheme.error,
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier.padding(4.dp)
                        ) {
                            Text(
                                text = "$daysLeft дн.",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            if (software.licenseExpiryDate > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Divider()
                Spacer(modifier = Modifier.height(8.dp))

                val expiryDate = DateUtils.formatTimestamp(software.licenseExpiryDate)
                Text(
                    "Истекает: $expiryDate",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (software.equipmentId != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Привязано к оборудованию",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
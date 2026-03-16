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
import com.example.assetmanager.data.model.RepairRequest
import com.example.assetmanager.utils.DateUtils
import com.example.assetmanager.viewmodel.RepairViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepairListScreen(
    onCreateClick: () -> Unit,
    onEditClick: (RepairRequest) -> Unit,
    onBackClick: () -> Unit,
    viewModel: RepairViewModel = viewModel()
) {
    val repairsList by viewModel.repairsList.collectAsState()

    var showActiveOnly by remember { mutableStateOf(false) }

    val displayList = if (showActiveOnly) {
        repairsList.filter { it.status != "выполнено" }
    } else {
        repairsList
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Заявки на ремонт") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    IconButton(onClick = onCreateClick) {
                        Icon(Icons.Default.Add, contentDescription = "Создать")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateClick) {
                Icon(Icons.Default.Add, contentDescription = "Создать")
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
                            Text("Всего заявок:", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                repairsList.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Активные:", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                repairsList.count { it.status != "выполнено" }.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Фильтр
            FilterChip(
                selected = showActiveOnly,
                onClick = { showActiveOnly = !showActiveOnly },
                label = { Text("Только активные") },
                leadingIcon = {
                    if (showActiveOnly) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Список заявок
            if (displayList.isEmpty()) {
                EmptyState(
                    if (showActiveOnly) "Нет активных заявок" else "Нет заявок на ремонт"
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(displayList) { repair ->
                        RepairCard(
                            repair = repair,
                            onClick = { onEditClick(repair) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RepairCard(repair: RepairRequest, onClick: () -> Unit) {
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
                        text = "Заявка #${repair.id.take(6)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Оборудование: ${repair.equipmentId.take(8)}...",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        "От: ${repair.reporterName}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                StatusBadgeRepair(repair.status)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                repair.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(12.dp))

            Divider()

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        "Создано:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        DateUtils.formatTimestamp(repair.createdAt),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (repair.createdAt != repair.updatedAt) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "Обновлено:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            DateUtils.formatTimestamp(repair.updatedAt),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatusBadgeRepair(status: String) {
    val (color, text) = when (status) {
        "ожидание" -> Pair(MaterialTheme.colorScheme.primary, "Ожидание")
        "в работе" -> Pair(MaterialTheme.colorScheme.secondary, "В работе")
        "выполнено" -> Pair(MaterialTheme.colorScheme.tertiary, "Выполнено")
        else -> Pair(MaterialTheme.colorScheme.onSurfaceVariant, status)
    }

    Surface(
        color = color,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
package com.example.assetmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onEquipmentClick: () -> Unit,
    onSoftwareClick: () -> Unit,
    onMovesClick: () -> Unit,
    onRepairsClick: () -> Unit,
    onReportsClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Учёт техники и ПО") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onEquipmentClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Оборудование")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onSoftwareClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Программное обеспечение")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onMovesClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Перемещения")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onRepairsClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Заявки на ремонт")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onReportsClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Отчёты")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onSettingsClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Настройки")
            }
        }
    }
}
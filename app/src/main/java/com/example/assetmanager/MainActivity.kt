package com.example.assetmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.assetmanager.data.model.Equipment
import com.example.assetmanager.data.model.RepairRequest
import com.example.assetmanager.data.model.Software
import com.example.assetmanager.ui.screens.*
import com.example.assetmanager.ui.theme.AssetManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AssetManagerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentScreen by remember { mutableStateOf("main") }
                    var currentEquipment by remember { mutableStateOf<Equipment?>(null) }
                    var currentSoftware by remember { mutableStateOf<Software?>(null) }
                    var currentRepair by remember { mutableStateOf<RepairRequest?>(null) }

                    when (currentScreen) {
                        "main" -> MainScreen(
                            onEquipmentClick = { currentScreen = "equipment_list" },
                            onSoftwareClick = { currentScreen = "software_list" },
                            onMovesClick = { currentScreen = "moves_list" },
                            onRepairsClick = { currentScreen = "repairs_list" },
                            onReportsClick = { currentScreen = "reports" },
                            onSettingsClick = { currentScreen = "settings" }
                        )

                        "equipment_list" -> EquipmentListScreen(
                            onAddClick = {
                                currentEquipment = null
                                currentScreen = "equipment_form"
                            },
                            onEditClick = { equipment ->
                                currentEquipment = equipment
                                currentScreen = "equipment_form"
                            },
                            onBackClick = { currentScreen = "main" }
                        )

                        "equipment_form" -> EquipmentFormScreen(
                            equipment = currentEquipment,
                            onSave = { currentScreen = "equipment_list" },
                            onCancel = { currentScreen = "equipment_list" }
                        )

                        "software_list" -> SoftwareListScreen(
                            onAddClick = {
                                currentSoftware = null
                                currentScreen = "software_form"
                            },
                            onEditClick = { software ->
                                currentSoftware = software
                                currentScreen = "software_form"
                            },
                            onBackClick = { currentScreen = "main" }
                        )

                        "software_form" -> SoftwareFormScreen(
                            software = currentSoftware,
                            onSave = { currentScreen = "software_list" },
                            onCancel = { currentScreen = "software_list" }
                        )

                        "moves_list" -> MovesListScreen(
                            onBackClick = { currentScreen = "main" }
                        )

                        "repairs_list" -> RepairListScreen(
                            onCreateClick = {
                                currentRepair = null
                                currentScreen = "repair_form"
                            },
                            onEditClick = { repair ->
                                currentRepair = repair
                                currentScreen = "repair_form"
                            },
                            onBackClick = { currentScreen = "main" }
                        )

                        "repair_form" -> RepairFormScreen(
                            repair = currentRepair,
                            onSave = { currentScreen = "repairs_list" },
                            onCancel = { currentScreen = "repairs_list" }
                        )

                        "reports" -> ReportsScreen(
                            onBackClick = { currentScreen = "main" }
                        )

                        "settings" -> SettingsScreen(
                            onBackClick = { currentScreen = "main" }
                        )
                    }
                }
            }
        }
    }
}
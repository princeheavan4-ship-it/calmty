package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.outlined.ContactPhone
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppDatabase
import com.example.data.SupportRepository
import com.example.ui.SupportViewModel
import com.example.ui.SupportViewModelFactory
import com.example.ui.screens.EducationScreen
import com.example.ui.screens.MedicationScreen
import com.example.ui.screens.PortalScreen
import com.example.ui.screens.SymptomScreen
import com.example.ui.theme.MyApplicationTheme

enum class SupportTab {
    MEDICATIONS,
    SYMPTOMS,
    PORTAL,
    EDUCATION
}

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(this) }
    private val repository by lazy { SupportRepository(database) }
    private val viewModel: SupportViewModel by viewModels {
        SupportViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppLayout(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppLayout(viewModel: SupportViewModel) {
    var activeTab by remember { mutableStateOf(SupportTab.MEDICATIONS) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = activeTab == SupportTab.MEDICATIONS,
                    onClick = { activeTab = SupportTab.MEDICATIONS },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == SupportTab.MEDICATIONS) Icons.Filled.MedicalServices else Icons.Outlined.MedicalServices,
                            contentDescription = "Medications"
                        )
                    },
                    label = { Text("Med Schedule", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_medications")
                )
                NavigationBarItem(
                    selected = activeTab == SupportTab.SYMPTOMS,
                    onClick = { activeTab = SupportTab.SYMPTOMS },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == SupportTab.SYMPTOMS) Icons.Filled.SelfImprovement else Icons.Outlined.SelfImprovement,
                            contentDescription = "Symptom logs and coping tools"
                        )
                    },
                    label = { Text("Symptom/Coping", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_symptoms")
                )
                NavigationBarItem(
                    selected = activeTab == SupportTab.PORTAL,
                    onClick = { activeTab = SupportTab.PORTAL },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == SupportTab.PORTAL) Icons.Filled.ContactPhone else Icons.Outlined.ContactPhone,
                            contentDescription = "Caregiver portal"
                        )
                    },
                    label = { Text("Care Portal", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_portal")
                )
                NavigationBarItem(
                    selected = activeTab == SupportTab.EDUCATION,
                    onClick = { activeTab = SupportTab.EDUCATION },
                    icon = {
                        Icon(
                            imageVector = if (activeTab == SupportTab.EDUCATION) Icons.Filled.MenuBook else Icons.Outlined.MenuBook,
                            contentDescription = "Insights"
                        )
                    },
                    label = { Text("Insights/Game", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_education")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (activeTab) {
                SupportTab.MEDICATIONS -> MedicationScreen(viewModel = viewModel)
                SupportTab.SYMPTOMS -> SymptomScreen(viewModel = viewModel)
                SupportTab.PORTAL -> PortalScreen(viewModel = viewModel)
                SupportTab.EDUCATION -> EducationScreen()
            }
        }
    }
}

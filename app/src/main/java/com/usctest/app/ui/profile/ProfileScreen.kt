package com.usctest.app.ui.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.regular.ArrowLeft
import com.adamglin.phosphoricons.regular.CaretRight
import com.adamglin.phosphoricons.regular.User
import com.usctest.app.data.OfficialsRepository
import com.usctest.app.data.SettingsRepository
import com.usctest.app.ui.common.DatePickerField
import com.usctest.app.ui.common.FilingDateHint
import com.usctest.app.ui.common.LabeledTextField
import com.usctest.app.ui.common.SelectableList
import com.usctest.app.ui.common.rememberViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.datetime.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    settingsRepository: SettingsRepository,
    officialsRepository: OfficialsRepository,
    onBack: () -> Unit,
) {
    val viewModel = rememberViewModel { ProfileViewModel(settingsRepository, officialsRepository) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var name by remember { mutableStateOf("") }
    var testDate by remember { mutableStateOf<LocalDate?>(null) }
    var filingDate by remember { mutableStateOf<LocalDate?>(null) }
    var showStatePicker by remember { mutableStateOf(false) }
    var showRepPicker by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val profile = viewModel.loadProfile()
        name = profile.name.orEmpty()
        testDate = profile.testDate
        filingDate = profile.filingDate
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = PhosphorIcons.Regular.ArrowLeft, contentDescription = "Back")
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.size(80.dp),
            ) {
                Icon(
                    imageVector = PhosphorIcons.Regular.User,
                    contentDescription = null,
                    modifier = Modifier.padding(20.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            LabeledTextField(
                label = "Name",
                value = name,
                onValueChange = { name = it },
                placeholder = "Enter your name",
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                DatePickerField(label = "Interview date", date = testDate, onDateSelected = { testDate = it })
                Text(
                    text = "Your USCIS naturalization interview — powers your study timeline and countdown.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                DatePickerField(label = "Filing date", date = filingDate, onDateSelected = { filingDate = it })
                FilingDateHint()
            }

            Surface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column {
                    ProfileLocationRow(
                        label = "State",
                        value = uiState.selectedState?.stateName ?: "Not set",
                        onClick = { showStatePicker = true },
                        showTopDivider = false,
                    )
                    ProfileLocationRow(
                        label = "Representative",
                        value = uiState.selectedRepresentative ?: "Not set",
                        onClick = { if (uiState.selectedState != null) showRepPicker = true },
                    )
                }
            }

            Button(
                onClick = { viewModel.save(name, testDate, filingDate, onBack) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Save")
            }
        }
    }

    if (showStatePicker) {
        ProfilePickerDialog(title = "Select your state", onDismiss = { showStatePicker = false }) {
            SelectableList(
                items = uiState.states.map { it.stateName to it.stateCode },
                selectedLabel = uiState.selectedState?.stateName,
                onSelect = { code ->
                    viewModel.selectState(code)
                    showStatePicker = false
                    val hasReps = uiState.states.firstOrNull { it.stateCode == code }?.representatives?.isNotEmpty() == true
                    if (hasReps) showRepPicker = true
                },
                modifier = Modifier.fillMaxSize(),
                searchable = true,
                searchPlaceholder = "Search states",
            )
        }
    }

    if (showRepPicker) {
        ProfilePickerDialog(title = "Select your representative", onDismiss = { showRepPicker = false }) {
            SelectableList(
                items = (uiState.selectedState?.representatives ?: emptyList()).map { it to it },
                selectedLabel = uiState.selectedRepresentative,
                onSelect = { repName ->
                    viewModel.selectRepresentative(repName)
                    showRepPicker = false
                },
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun ProfileLocationRow(label: String, value: String, onClick: () -> Unit, showTopDivider: Boolean = true) {
    if (showTopDivider) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Icon(
                imageVector = PhosphorIcons.Regular.CaretRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun ProfilePickerDialog(title: String, onDismiss: () -> Unit, content: @Composable () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Box(modifier = Modifier.fillMaxWidth().padding(top = 4.dp)) { content() } },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        },
    )
}

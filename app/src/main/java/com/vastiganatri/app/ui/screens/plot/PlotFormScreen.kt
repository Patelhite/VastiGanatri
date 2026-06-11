package com.vastiganatri.app.ui.screens.plot

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vastiganatri.app.R
import com.vastiganatri.app.ui.components.AppDropdownField
import com.vastiganatri.app.ui.components.AppRadioGroup
import com.vastiganatri.app.ui.components.AppTextField
import com.vastiganatri.app.ui.components.SectionHeader
import com.vastiganatri.app.util.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlotFormScreen(
    plotId: Int,
    onNavigateBack: () -> Unit,
    viewModel: PlotViewModel = hiltViewModel()
) {
    val isEditing = plotId != 0

    val lineNo by viewModel.lineNo.collectAsStateWithLifecycle()
    val buildingNo by viewModel.buildingNo.collectAsStateWithLifecycle()
    val censusHouseNo by viewModel.censusHouseNo.collectAsStateWithLifecycle()
    val floorType by viewModel.floorType.collectAsStateWithLifecycle()
    val wallType by viewModel.wallType.collectAsStateWithLifecycle()
    val roofType by viewModel.roofType.collectAsStateWithLifecycle()
    val usage by viewModel.usage.collectAsStateWithLifecycle()
    val condition by viewModel.condition.collectAsStateWithLifecycle()

    LaunchedEffect(plotId) {
        if (isEditing) {
            viewModel.loadPlotForEdit(plotId)
        } else {
            viewModel.resetForm()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            if (isEditing) R.string.edit_plot else R.string.add_plot
                        ),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Building Information Section
            SectionHeader(title = stringResource(R.string.section_building_info))

            AppTextField(
                label = stringResource(R.string.line_no),
                value = lineNo,
                onValueChange = { viewModel.lineNo.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppTextField(
                label = stringResource(R.string.building_no),
                value = buildingNo,
                onValueChange = { viewModel.buildingNo.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppTextField(
                label = stringResource(R.string.census_house_no),
                value = censusHouseNo,
                onValueChange = { viewModel.censusHouseNo.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Structure Details Section
            SectionHeader(title = stringResource(R.string.section_structure))

            AppDropdownField(
                label = stringResource(R.string.floor_type),
                options = Constants.FLOOR_TYPES,
                selectedOption = floorType,
                onOptionSelected = { viewModel.floorType.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppDropdownField(
                label = stringResource(R.string.wall_type),
                options = Constants.WALL_TYPES,
                selectedOption = wallType,
                onOptionSelected = { viewModel.wallType.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppDropdownField(
                label = stringResource(R.string.roof_type),
                options = Constants.ROOF_TYPES,
                selectedOption = roofType,
                onOptionSelected = { viewModel.roofType.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppRadioGroup(
                label = stringResource(R.string.usage_type),
                options = Constants.USAGE_TYPES,
                selectedOption = usage,
                onOptionSelected = { viewModel.usage.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppRadioGroup(
                label = stringResource(R.string.condition_type),
                options = Constants.CONDITION_TYPES,
                selectedOption = condition,
                onOptionSelected = { viewModel.condition.value = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Save / Update Button
            Button(
                onClick = {
                    viewModel.saveFormAsPlot(if (isEditing) plotId else null)
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = stringResource(if (isEditing) R.string.update else R.string.save),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

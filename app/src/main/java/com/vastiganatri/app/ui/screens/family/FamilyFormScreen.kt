package com.vastiganatri.app.ui.screens.family

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.vastiganatri.app.R
import com.vastiganatri.app.ui.components.AppCheckboxField
import com.vastiganatri.app.ui.components.AppDropdownField
import com.vastiganatri.app.ui.components.AppRadioGroup
import com.vastiganatri.app.ui.components.AppTextField
import com.vastiganatri.app.ui.components.SectionHeader
import com.vastiganatri.app.util.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyFormScreen(
    plotId: Int,
    familyId: Int,
    onNavigateBack: () -> Unit,
    viewModel: FamilyViewModel = hiltViewModel()
) {
    val isEditing = familyId != -1

    val mainPersonName by viewModel.mainPersonName.collectAsState()
    val gender by viewModel.gender.collectAsState()
    val caste by viewModel.caste.collectAsState()
    val personCount by viewModel.personCount.collectAsState()
    val coupleCount by viewModel.coupleCount.collectAsState()
    val ownership by viewModel.ownership.collectAsState()
    val numberOfRooms by viewModel.numberOfRooms.collectAsState()
    val bhoNo by viewModel.bhoNo.collectAsState()
    val waterSource by viewModel.waterSource.collectAsState()
    val waterAvailability by viewModel.waterAvailability.collectAsState()
    val toilet by viewModel.toilet.collectAsState()
    val sewageType by viewModel.sewageType.collectAsState()
    val wasteDisposal by viewModel.wasteDisposal.collectAsState()
    val bathroom by viewModel.bathroom.collectAsState()
    val lighting by viewModel.lighting.collectAsState()
    val kitchen by viewModel.kitchen.collectAsState()
    val fuel by viewModel.fuel.collectAsState()
    val radio by viewModel.radio.collectAsState()
    val tv by viewModel.tv.collectAsState()
    val internet by viewModel.internet.collectAsState()
    val computer by viewModel.computer.collectAsState()
    val phoneType by viewModel.phoneType.collectAsState()
    val vehicle by viewModel.vehicle.collectAsState()
    val car by viewModel.car.collectAsState()
    val grainsUsed by viewModel.grainsUsed.collectAsState()

    LaunchedEffect(familyId) {
        if (isEditing) {
            viewModel.loadFamilyForEdit(familyId)
        } else {
            viewModel.resetForm()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditing) stringResource(R.string.edit_family)
                        else stringResource(R.string.add_family),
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
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // ─── Section 1: Basic Information ───────────────────────────
            SectionHeader(title = stringResource(R.string.section_basic_info))

            AppTextField(
                value = mainPersonName,
                onValueChange = { viewModel.mainPersonName.value = it },
                label = stringResource(R.string.main_person_name)
            )

            AppRadioGroup(
                label = stringResource(R.string.gender),
                options = Constants.GENDER_OPTIONS,
                selectedOption = gender,
                onOptionSelected = { viewModel.gender.value = it }
            )

            AppDropdownField(
                label = stringResource(R.string.caste),
                options = Constants.CASTE_OPTIONS,
                selectedOption = caste,
                onOptionSelected = { viewModel.caste.value = it }
            )

            AppTextField(
                value = if (personCount == 0) "" else personCount.toString(),
                onValueChange = { viewModel.personCount.value = it.toIntOrNull() ?: 0 },
                label = stringResource(R.string.person_count),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            AppTextField(
                value = if (coupleCount == 0) "" else coupleCount.toString(),
                onValueChange = { viewModel.coupleCount.value = it.toIntOrNull() ?: 0 },
                label = stringResource(R.string.couple_count),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ─── Section 2: Housing Details ─────────────────────────────
            SectionHeader(title = stringResource(R.string.section_housing))

            AppRadioGroup(
                label = stringResource(R.string.ownership),
                options = Constants.OWNERSHIP_OPTIONS,
                selectedOption = ownership,
                onOptionSelected = { viewModel.ownership.value = it }
            )

            AppTextField(
                value = if (numberOfRooms == 0) "" else numberOfRooms.toString(),
                onValueChange = { viewModel.numberOfRooms.value = it.toIntOrNull() ?: 0 },
                label = stringResource(R.string.number_of_rooms),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            AppTextField(
                value = bhoNo,
                onValueChange = { viewModel.bhoNo.value = it },
                label = stringResource(R.string.bho_no)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ─── Section 3: Water & Sanitation ──────────────────────────
            SectionHeader(title = stringResource(R.string.section_water_sanitation))

            AppDropdownField(
                label = stringResource(R.string.water_source),
                options = Constants.WATER_SOURCE_OPTIONS,
                selectedOption = waterSource,
                onOptionSelected = { viewModel.waterSource.value = it }
            )

            AppRadioGroup(
                label = stringResource(R.string.water_availability),
                options = Constants.WATER_AVAILABILITY_OPTIONS,
                selectedOption = waterAvailability,
                onOptionSelected = { viewModel.waterAvailability.value = it }
            )

            AppRadioGroup(
                label = stringResource(R.string.toilet),
                options = Constants.TOILET_OPTIONS,
                selectedOption = toilet,
                onOptionSelected = { viewModel.toilet.value = it }
            )

            AppDropdownField(
                label = stringResource(R.string.sewage_type),
                options = Constants.SEWAGE_OPTIONS,
                selectedOption = sewageType,
                onOptionSelected = { viewModel.sewageType.value = it }
            )

            AppRadioGroup(
                label = stringResource(R.string.waste_disposal),
                options = Constants.WASTE_DISPOSAL_OPTIONS,
                selectedOption = wasteDisposal,
                onOptionSelected = { viewModel.wasteDisposal.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.bathroom),
                checked = bathroom,
                onCheckedChange = { viewModel.bathroom.value = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ─── Section 4: Utilities & Kitchen ─────────────────────────
            SectionHeader(title = stringResource(R.string.section_utilities))

            AppRadioGroup(
                label = stringResource(R.string.lighting),
                options = Constants.LIGHTING_OPTIONS,
                selectedOption = lighting,
                onOptionSelected = { viewModel.lighting.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.kitchen),
                checked = kitchen,
                onCheckedChange = { viewModel.kitchen.value = it }
            )

            AppDropdownField(
                label = stringResource(R.string.fuel),
                options = Constants.FUEL_OPTIONS,
                selectedOption = fuel,
                onOptionSelected = { viewModel.fuel.value = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ─── Section 5: Assets & Communication ──────────────────────
            SectionHeader(title = stringResource(R.string.section_assets))

            AppCheckboxField(
                label = stringResource(R.string.radio),
                checked = radio,
                onCheckedChange = { viewModel.radio.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.tv),
                checked = tv,
                onCheckedChange = { viewModel.tv.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.internet),
                checked = internet,
                onCheckedChange = { viewModel.internet.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.computer),
                checked = computer,
                onCheckedChange = { viewModel.computer.value = it }
            )

            AppRadioGroup(
                label = stringResource(R.string.phone_type),
                options = Constants.PHONE_TYPE_OPTIONS,
                selectedOption = phoneType,
                onOptionSelected = { viewModel.phoneType.value = it }
            )

            AppRadioGroup(
                label = stringResource(R.string.vehicle),
                options = Constants.VEHICLE_OPTIONS,
                selectedOption = vehicle,
                onOptionSelected = { viewModel.vehicle.value = it }
            )

            AppCheckboxField(
                label = stringResource(R.string.car),
                checked = car,
                onCheckedChange = { viewModel.car.value = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ─── Section 6: Other ───────────────────────────────────────
            SectionHeader(title = stringResource(R.string.section_other))

            AppRadioGroup(
                label = stringResource(R.string.grains_used),
                options = Constants.GRAINS_OPTIONS,
                selectedOption = grainsUsed,
                onOptionSelected = { viewModel.grainsUsed.value = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ─── Save Button ────────────────────────────────────────────
            Button(
                onClick = {
                    viewModel.saveFamily(
                        plotId = plotId,
                        existingId = if (isEditing) familyId else null
                    )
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
                Icon(
                    imageVector = Icons.Default.Save,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = if (isEditing) stringResource(R.string.update)
                    else stringResource(R.string.save),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

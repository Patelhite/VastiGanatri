package com.vastiganatri.app.ui.screens.member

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
import com.vastiganatri.app.ui.components.AppDropdownField
import com.vastiganatri.app.ui.components.AppRadioGroup
import com.vastiganatri.app.ui.components.AppTextField
import com.vastiganatri.app.util.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemberFormScreen(
    familyId: Int,
    memberId: Int,
    onNavigateBack: () -> Unit,
    viewModel: MemberViewModel = hiltViewModel()
) {
    val isEditing = memberId != -1

    val name by viewModel.name.collectAsState()
    val gender by viewModel.gender.collectAsState()
    val age by viewModel.age.collectAsState()
    val caste by viewModel.caste.collectAsState()
    val relationWithHead by viewModel.relationWithHead.collectAsState()

    LaunchedEffect(memberId) {
        if (isEditing) {
            viewModel.loadMemberForEdit(memberId)
        } else {
            viewModel.resetForm()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditing) stringResource(R.string.edit_member)
                        else stringResource(R.string.add_member),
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            AppTextField(
                value = name,
                onValueChange = { viewModel.name.value = it },
                label = stringResource(R.string.member_name)
            )

            AppRadioGroup(
                label = stringResource(R.string.gender),
                options = Constants.GENDER_OPTIONS,
                selectedOption = gender,
                onOptionSelected = { viewModel.gender.value = it }
            )

            AppTextField(
                value = age,
                onValueChange = { viewModel.age.value = it },
                label = stringResource(R.string.age),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            AppDropdownField(
                label = stringResource(R.string.caste),
                options = Constants.CASTE_OPTIONS,
                selectedOption = caste,
                onOptionSelected = { viewModel.caste.value = it }
            )

            AppDropdownField(
                label = stringResource(R.string.relation_with_head),
                options = Constants.RELATIONSHIP_OPTIONS,
                selectedOption = relationWithHead,
                onOptionSelected = { viewModel.relationWithHead.value = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.saveMember(
                        familyId = familyId,
                        existingId = if (isEditing) memberId else null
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

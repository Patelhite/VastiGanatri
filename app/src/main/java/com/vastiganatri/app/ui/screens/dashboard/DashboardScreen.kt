package com.vastiganatri.app.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Transgender
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.R
import com.vastiganatri.app.data.repository.FamilyRepository
import com.vastiganatri.app.data.repository.MemberRepository
import com.vastiganatri.app.data.repository.PlotRepository
import com.vastiganatri.app.ui.components.StatsCard
import com.vastiganatri.app.ui.theme.CardGradientEnd
import com.vastiganatri.app.ui.theme.CardGradientGreen
import com.vastiganatri.app.ui.theme.CardGradientOrange
import com.vastiganatri.app.ui.theme.CardGradientPurple
import com.vastiganatri.app.ui.theme.CardGradientStart
import com.vastiganatri.app.ui.theme.FemaleColor
import com.vastiganatri.app.ui.theme.MaleColor
import com.vastiganatri.app.ui.theme.TertiaryLight
import com.vastiganatri.app.ui.theme.TransgenderColor
import com.vastiganatri.app.ui.theme.WarningColor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    plotRepository: PlotRepository,
    familyRepository: FamilyRepository,
    memberRepository: MemberRepository
) : ViewModel() {

    val plotCount: StateFlow<Int> = plotRepository.getPlotCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val familyCount: StateFlow<Int> = familyRepository.getFamilyCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val memberCount: StateFlow<Int> = memberRepository.getMemberCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val maleCount: StateFlow<Int> = memberRepository.getMaleCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val femaleCount: StateFlow<Int> = memberRepository.getFemaleCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val transgenderCount: StateFlow<Int> = memberRepository.getTransgenderCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToPlots: () -> Unit,
    onNavigateToReports: () -> Unit,
    onLogout: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val plotCount by viewModel.plotCount.collectAsStateWithLifecycle()
    val familyCount by viewModel.familyCount.collectAsStateWithLifecycle()
    val memberCount by viewModel.memberCount.collectAsStateWithLifecycle()
    val maleCount by viewModel.maleCount.collectAsStateWithLifecycle()
    val femaleCount by viewModel.femaleCount.collectAsStateWithLifecycle()
    val transgenderCount by viewModel.transgenderCount.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.dashboard),
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = stringResource(R.string.logout),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Section Header: Statistics
            item(span = { GridItemSpan(2) }) {
                Text(
                    text = stringResource(R.string.statistics),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            // Stats Cards
            item {
                StatsCard(
                    title = stringResource(R.string.total_plots),
                    value = plotCount.toString(),
                    icon = Icons.Default.Map,
                    gradientStart = CardGradientStart,
                    gradientEnd = CardGradientEnd
                )
            }

            item {
                StatsCard(
                    title = stringResource(R.string.total_families),
                    value = familyCount.toString(),
                    icon = Icons.Default.Groups,
                    gradientStart = CardGradientGreen,
                    gradientEnd = TertiaryLight
                )
            }

            item {
                StatsCard(
                    title = stringResource(R.string.total_population),
                    value = memberCount.toString(),
                    icon = Icons.Default.People,
                    gradientStart = CardGradientOrange,
                    gradientEnd = WarningColor
                )
            }

            item {
                StatsCard(
                    title = stringResource(R.string.male_count),
                    value = maleCount.toString(),
                    icon = Icons.Default.Male,
                    gradientStart = MaleColor,
                    gradientEnd = Color(0xFF1976D2)
                )
            }

            item {
                StatsCard(
                    title = stringResource(R.string.female_count),
                    value = femaleCount.toString(),
                    icon = Icons.Default.Female,
                    gradientStart = FemaleColor,
                    gradientEnd = Color(0xFFC2185B)
                )
            }

            item {
                StatsCard(
                    title = stringResource(R.string.transgender_count),
                    value = transgenderCount.toString(),
                    icon = Icons.Default.Transgender,
                    gradientStart = TransgenderColor,
                    gradientEnd = CardGradientPurple
                )
            }

            // Section Header: Quick Actions
            item(span = { GridItemSpan(2) }) {
                Spacer(modifier = Modifier.height(8.dp))
            }

            item(span = { GridItemSpan(2) }) {
                Text(
                    text = stringResource(R.string.quick_actions),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            // Quick Action Cards
            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        title = stringResource(R.string.manage_plots),
                        icon = Icons.Default.Map,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        onClick = onNavigateToPlots,
                        modifier = Modifier.weight(1f)
                    )

                    QuickActionCard(
                        title = stringResource(R.string.view_reports),
                        icon = Icons.Default.Assessment,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        onClick = onNavigateToReports,
                        modifier = Modifier.weight(1f)
                    )

                    QuickActionCard(
                        title = stringResource(R.string.sync_data),
                        icon = Icons.Default.Sync,
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        onClick = { /* Placeholder for sync action */ },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = contentColor.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.size(28.dp),
                    tint = contentColor
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = contentColor,
                maxLines = 2
            )
        }
    }
}

package com.vastiganatri.app.ui.screens.plot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.data.local.entity.PlotEntity
import com.vastiganatri.app.data.local.entity.PlotWithFamilies
import com.vastiganatri.app.data.repository.FamilyRepository
import com.vastiganatri.app.data.repository.PlotRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlotViewModel @Inject constructor(
    private val plotRepository: PlotRepository,
    private val familyRepository: FamilyRepository
) : ViewModel() {

    // All plots from repository
    private val allPlots: StateFlow<List<PlotEntity>> = plotRepository.getAllPlots()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Search query
    val searchQuery = MutableStateFlow("")

    // Filtered plots based on search query
    val filteredPlots: StateFlow<List<PlotEntity>> = combine(
        allPlots,
        searchQuery
    ) { plots, query ->
        if (query.isBlank()) {
            plots
        } else {
            plots.filter { plot ->
                plot.buildingNo.contains(query, ignoreCase = true) ||
                        plot.censusHouseNo.contains(query, ignoreCase = true) ||
                        plot.lineNo.contains(query, ignoreCase = true) ||
                        plot.usage.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Current plot detail with families
    private val _currentPlotId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val currentPlotDetail: StateFlow<PlotWithFamilies?> = _currentPlotId
        .flatMapLatest { plotId ->
            if (plotId != null) {
                plotRepository.getPlotWithFamilies(plotId)
            } else {
                flowOf(null)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Family count map for list display
    val familyCountMap: StateFlow<Map<Int, Int>> = familyRepository.getFamilyCountByPlot()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    // Form state fields
    val lineNo = MutableStateFlow("")
    val buildingNo = MutableStateFlow("")
    val censusHouseNo = MutableStateFlow("")
    val floorType = MutableStateFlow("")
    val wallType = MutableStateFlow("")
    val roofType = MutableStateFlow("")
    val usage = MutableStateFlow("")
    val condition = MutableStateFlow("")

    // Delete confirmation state
    private val _showDeleteDialog = MutableStateFlow(false)
    val showDeleteDialog: StateFlow<Boolean> = _showDeleteDialog.asStateFlow()

    private val _plotToDelete = MutableStateFlow<Int?>(null)
    val plotToDelete: StateFlow<Int?> = _plotToDelete.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        searchQuery.value = query
    }

    fun loadPlotDetail(plotId: Int) {
        _currentPlotId.value = plotId
    }

    fun savePlot(plot: PlotEntity) {
        viewModelScope.launch {
            if (plot.id == 0) {
                plotRepository.insertPlot(plot)
            } else {
                plotRepository.updatePlot(plot)
            }
        }
    }

    fun deletePlot(plotId: Int) {
        viewModelScope.launch {
            plotRepository.deletePlotById(plotId)
        }
    }

    fun requestDelete(plotId: Int) {
        _plotToDelete.value = plotId
        _showDeleteDialog.value = true
    }

    fun confirmDelete() {
        _plotToDelete.value?.let { id ->
            deletePlot(id)
        }
        dismissDeleteDialog()
    }

    fun dismissDeleteDialog() {
        _showDeleteDialog.value = false
        _plotToDelete.value = null
    }

    fun loadPlotForEdit(plotId: Int) {
        viewModelScope.launch {
            val plot = plotRepository.getPlotById(plotId)
            plot?.let {
                lineNo.value = it.lineNo
                buildingNo.value = it.buildingNo
                censusHouseNo.value = it.censusHouseNo
                floorType.value = it.floorType
                wallType.value = it.wallType
                roofType.value = it.roofType
                usage.value = it.usage
                condition.value = it.condition
            }
        }
    }

    fun resetForm() {
        lineNo.value = ""
        buildingNo.value = ""
        censusHouseNo.value = ""
        floorType.value = ""
        wallType.value = ""
        roofType.value = ""
        usage.value = ""
        condition.value = ""
    }

    fun saveFormAsPlot(existingId: Int?) {
        val plot = PlotEntity(
            id = existingId ?: 0,
            lineNo = lineNo.value.trim(),
            buildingNo = buildingNo.value.trim(),
            censusHouseNo = censusHouseNo.value.trim(),
            floorType = floorType.value.trim(),
            wallType = wallType.value.trim(),
            roofType = roofType.value.trim(),
            usage = usage.value.trim(),
            condition = condition.value.trim()
        )
        savePlot(plot)
    }
}

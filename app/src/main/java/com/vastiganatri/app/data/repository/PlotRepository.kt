package com.vastiganatri.app.data.repository

import com.vastiganatri.app.data.local.dao.PlotDao
import com.vastiganatri.app.data.local.entity.PlotEntity
import com.vastiganatri.app.data.local.relations.PlotWithFamilies
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlotRepository @Inject constructor(
    private val plotDao: PlotDao
) {
    fun getAllPlots(): Flow<List<PlotEntity>> = plotDao.getAllPlots()
    fun getPlotByIdFlow(id: Int): Flow<PlotEntity?> = plotDao.getPlotByIdFlow(id)
    fun getPlotWithFamilies(plotId: Int): Flow<PlotWithFamilies?> = plotDao.getPlotWithFamilies(plotId)
    fun getAllPlotsWithFamilies(): Flow<List<PlotWithFamilies>> = plotDao.getAllPlotsWithFamilies()
    fun searchPlots(query: String): Flow<List<PlotEntity>> = plotDao.searchPlots(query)
    fun getPlotCount(): Flow<Int> = plotDao.getPlotCount()
    suspend fun getPlotById(id: Int): PlotEntity? = plotDao.getPlotById(id)
    suspend fun insertPlot(plot: PlotEntity): Long = plotDao.insertPlot(plot)
    suspend fun updatePlot(plot: PlotEntity) = plotDao.updatePlot(plot)
    suspend fun deletePlot(plot: PlotEntity) = plotDao.deletePlot(plot)
    suspend fun deletePlotById(id: Int) = plotDao.deletePlotById(id)
}

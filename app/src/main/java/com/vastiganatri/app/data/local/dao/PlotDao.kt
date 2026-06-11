package com.vastiganatri.app.data.local.dao

import androidx.room.*
import com.vastiganatri.app.data.local.entity.PlotEntity
import com.vastiganatri.app.data.local.relations.PlotWithFamilies
import kotlinx.coroutines.flow.Flow

@Dao
interface PlotDao {
    @Query("SELECT * FROM plots ORDER BY createdAt DESC")
    fun getAllPlots(): Flow<List<PlotEntity>>

    @Query("SELECT * FROM plots WHERE id = :id")
    suspend fun getPlotById(id: Int): PlotEntity?

    @Query("SELECT * FROM plots WHERE id = :id")
    fun getPlotByIdFlow(id: Int): Flow<PlotEntity?>

    @Transaction
    @Query("SELECT * FROM plots WHERE id = :plotId")
    fun getPlotWithFamilies(plotId: Int): Flow<PlotWithFamilies?>

    @Transaction
    @Query("SELECT * FROM plots ORDER BY createdAt DESC")
    fun getAllPlotsWithFamilies(): Flow<List<PlotWithFamilies>>

    @Query("SELECT * FROM plots WHERE lineNo LIKE '%' || :query || '%' OR buildingNo LIKE '%' || :query || '%' OR censusHouseNo LIKE '%' || :query || '%'")
    fun searchPlots(query: String): Flow<List<PlotEntity>>

    @Query("SELECT COUNT(*) FROM plots")
    fun getPlotCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlot(plot: PlotEntity): Long

    @Update
    suspend fun updatePlot(plot: PlotEntity)

    @Delete
    suspend fun deletePlot(plot: PlotEntity)

    @Query("DELETE FROM plots WHERE id = :id")
    suspend fun deletePlotById(id: Int)
}

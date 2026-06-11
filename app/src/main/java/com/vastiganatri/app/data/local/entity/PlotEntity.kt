package com.vastiganatri.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plots")
data class PlotEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val lineNo: String = "",
    val buildingNo: String = "",
    val censusHouseNo: String = "",
    val floorType: String = "",      // Clay / Wood / Brick-Stone-Cement / Tiles
    val wallType: String = "",       // Grass-Bamboo / Plastic / Soil / Wood / Stone / Brick Concrete
    val roofType: String = "",       // Grass Thatch / Brick / Stone / Slate / Sheet / Concrete
    val usage: String = "",          // Residence / Residence+ / Shop / School
    val condition: String = "",      // Good / Habitable / Ruins
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

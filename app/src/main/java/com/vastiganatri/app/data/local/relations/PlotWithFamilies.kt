package com.vastiganatri.app.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.entity.PlotEntity

data class PlotWithFamilies(
    @Embedded val plot: PlotEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "plotId"
    )
    val families: List<FamilyEntity>
)

package com.vastiganatri.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "families",
    foreignKeys = [ForeignKey(
        entity = PlotEntity::class,
        parentColumns = ["id"],
        childColumns = ["plotId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class FamilyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(index = true) val plotId: Int,
    val familyNo: Int = 1,
    val personCount: Int = 0,
    val mainPersonName: String = "",
    val gender: String = "",           // Male / Female / Transgender
    val caste: String = "",            // SC / ST / Others
    val ownership: String = "",        // Own / Rented / Other
    val numberOfRooms: Int = 1,
    val coupleCount: Int = 0,
    val waterSource: String = "",      // Tap (Clean) / Tap (Dirty) / Borewell / River-Lake / Bottled
    val waterAvailability: String = "", // On Premises / Near / Far
    val lighting: String = "",         // Electricity / Kerosene / Solar
    val toilet: String = "",           // Available / Open Defecation
    val sewageType: String = "",       // Sewerage / Septic Tank
    val wasteDisposal: String = "",    // Closed / Open
    val bathroom: Boolean = false,
    val kitchen: Boolean = false,
    val fuel: String = "",             // Wood / Dung / LPG-PNG / Solar
    val radio: Boolean = false,
    val tv: Boolean = false,
    val internet: Boolean = false,
    val computer: Boolean = false,
    val phoneType: String = "",        // Smartphone / Common Phone
    val vehicle: String = "",          // Bicycle / Bike / Both / None
    val car: Boolean = false,
    val grainsUsed: String = "",       // Wheat / Millet
    val bhoNo: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

package com.vastiganatri.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "members",
    foreignKeys = [ForeignKey(
        entity = FamilyEntity::class,
        parentColumns = ["id"],
        childColumns = ["familyId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class MemberEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(index = true) val familyId: Int,
    val name: String = "",
    val gender: String = "",            // Male / Female / Transgender
    val category: String = "",          // SC / ST / OBC / General
    val age: Int = 0,
    val relationship: String = "",       // Relationship with family head
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

package com.vastiganatri.app.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.entity.MemberEntity

data class FamilyWithMembers(
    @Embedded val family: FamilyEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "familyId"
    )
    val members: List<MemberEntity>
)

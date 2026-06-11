package com.vastiganatri.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.vastiganatri.app.data.local.dao.FamilyDao
import com.vastiganatri.app.data.local.dao.MemberDao
import com.vastiganatri.app.data.local.dao.PlotDao
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.entity.MemberEntity
import com.vastiganatri.app.data.local.entity.PlotEntity

@Database(
    entities = [PlotEntity::class, FamilyEntity::class, MemberEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun plotDao(): PlotDao
    abstract fun familyDao(): FamilyDao
    abstract fun memberDao(): MemberDao
}

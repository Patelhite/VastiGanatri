package com.vastiganatri.app.data.local.dao

import androidx.room.*
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.relations.FamilyWithMembers
import kotlinx.coroutines.flow.Flow

@Dao
interface FamilyDao {
    @Query("SELECT * FROM families WHERE plotId = :plotId ORDER BY familyNo ASC")
    fun getFamiliesByPlotId(plotId: Int): Flow<List<FamilyEntity>>

    @Query("SELECT * FROM families ORDER BY createdAt DESC")
    fun getAllFamilies(): Flow<List<FamilyEntity>>

    @Query("SELECT * FROM families WHERE id = :id")
    suspend fun getFamilyById(id: Int): FamilyEntity?

    @Query("SELECT * FROM families WHERE id = :id")
    fun getFamilyByIdFlow(id: Int): Flow<FamilyEntity?>

    @Transaction
    @Query("SELECT * FROM families WHERE id = :familyId")
    fun getFamilyWithMembers(familyId: Int): Flow<FamilyWithMembers?>

    @Query("SELECT * FROM families WHERE mainPersonName LIKE '%' || :query || '%'")
    fun searchFamilies(query: String): Flow<List<FamilyEntity>>

    @Query("SELECT COUNT(*) FROM families")
    fun getFamilyCount(): Flow<Int>

    @Query("SELECT COALESCE(MAX(familyNo), 0) + 1 FROM families WHERE plotId = :plotId")
    suspend fun getNextFamilyNo(plotId: Int): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFamily(family: FamilyEntity): Long

    @Update
    suspend fun updateFamily(family: FamilyEntity)

    @Delete
    suspend fun deleteFamily(family: FamilyEntity)

    @Query("DELETE FROM families WHERE id = :id")
    suspend fun deleteFamilyById(id: Int)
}

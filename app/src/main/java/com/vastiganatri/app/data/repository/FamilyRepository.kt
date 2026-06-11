package com.vastiganatri.app.data.repository

import com.vastiganatri.app.data.local.dao.FamilyDao
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.relations.FamilyWithMembers
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FamilyRepository @Inject constructor(
    private val familyDao: FamilyDao
) {
    fun getFamiliesByPlotId(plotId: Int): Flow<List<FamilyEntity>> = familyDao.getFamiliesByPlotId(plotId)
    fun getAllFamilies(): Flow<List<FamilyEntity>> = familyDao.getAllFamilies()
    fun getFamilyByIdFlow(id: Int): Flow<FamilyEntity?> = familyDao.getFamilyByIdFlow(id)
    fun getFamilyWithMembers(familyId: Int): Flow<FamilyWithMembers?> = familyDao.getFamilyWithMembers(familyId)
    fun searchFamilies(query: String): Flow<List<FamilyEntity>> = familyDao.searchFamilies(query)
    fun getFamilyCount(): Flow<Int> = familyDao.getFamilyCount()
    suspend fun getFamilyById(id: Int): FamilyEntity? = familyDao.getFamilyById(id)
    suspend fun getNextFamilyNo(plotId: Int): Int = familyDao.getNextFamilyNo(plotId)
    suspend fun insertFamily(family: FamilyEntity): Long = familyDao.insertFamily(family)
    suspend fun updateFamily(family: FamilyEntity) = familyDao.updateFamily(family)
    suspend fun deleteFamily(family: FamilyEntity) = familyDao.deleteFamily(family)
    suspend fun deleteFamilyById(id: Int) = familyDao.deleteFamilyById(id)
}

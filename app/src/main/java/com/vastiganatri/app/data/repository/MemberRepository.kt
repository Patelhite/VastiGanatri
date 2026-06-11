package com.vastiganatri.app.data.repository

import com.vastiganatri.app.data.local.dao.MemberDao
import com.vastiganatri.app.data.local.entity.MemberEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemberRepository @Inject constructor(
    private val memberDao: MemberDao
) {
    fun getMembersByFamilyId(familyId: Int): Flow<List<MemberEntity>> = memberDao.getMembersByFamilyId(familyId)
    fun getAllMembers(): Flow<List<MemberEntity>> = memberDao.getAllMembers()
    fun getMemberByIdFlow(id: Int): Flow<MemberEntity?> = memberDao.getMemberByIdFlow(id)
    fun searchMembers(query: String): Flow<List<MemberEntity>> = memberDao.searchMembers(query)
    fun getMemberCount(): Flow<Int> = memberDao.getMemberCount()
    fun getMaleCount(): Flow<Int> = memberDao.getMaleCount()
    fun getFemaleCount(): Flow<Int> = memberDao.getFemaleCount()
    fun getTransgenderCount(): Flow<Int> = memberDao.getTransgenderCount()
    suspend fun getMemberById(id: Int): MemberEntity? = memberDao.getMemberById(id)
    suspend fun insertMember(member: MemberEntity): Long = memberDao.insertMember(member)
    suspend fun updateMember(member: MemberEntity) = memberDao.updateMember(member)
    suspend fun deleteMember(member: MemberEntity) = memberDao.deleteMember(member)
    suspend fun deleteMemberById(id: Int) = memberDao.deleteMemberById(id)
}

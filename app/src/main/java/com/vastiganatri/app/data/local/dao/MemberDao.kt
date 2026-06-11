package com.vastiganatri.app.data.local.dao

import androidx.room.*
import com.vastiganatri.app.data.local.entity.MemberEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MemberDao {
    @Query("SELECT * FROM members WHERE familyId = :familyId ORDER BY id ASC")
    fun getMembersByFamilyId(familyId: Int): Flow<List<MemberEntity>>

    @Query("SELECT * FROM members ORDER BY createdAt DESC")
    fun getAllMembers(): Flow<List<MemberEntity>>

    @Query("SELECT * FROM members WHERE id = :id")
    suspend fun getMemberById(id: Int): MemberEntity?

    @Query("SELECT * FROM members WHERE id = :id")
    fun getMemberByIdFlow(id: Int): Flow<MemberEntity?>

    @Query("SELECT * FROM members WHERE name LIKE '%' || :query || '%'")
    fun searchMembers(query: String): Flow<List<MemberEntity>>

    @Query("SELECT COUNT(*) FROM members")
    fun getMemberCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM members WHERE gender = 'Male'")
    fun getMaleCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM members WHERE gender = 'Female'")
    fun getFemaleCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM members WHERE gender = 'Transgender'")
    fun getTransgenderCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMember(member: MemberEntity): Long

    @Update
    suspend fun updateMember(member: MemberEntity)

    @Delete
    suspend fun deleteMember(member: MemberEntity)

    @Query("DELETE FROM members WHERE id = :id")
    suspend fun deleteMemberById(id: Int)
}

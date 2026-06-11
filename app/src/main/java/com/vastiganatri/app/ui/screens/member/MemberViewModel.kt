package com.vastiganatri.app.ui.screens.member

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.data.local.entity.MemberEntity
import com.vastiganatri.app.data.repository.MemberRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MemberViewModel @Inject constructor(
    private val memberRepository: MemberRepository
) : ViewModel() {

    private val _members = MutableStateFlow<List<MemberEntity>>(emptyList())
    val members: StateFlow<List<MemberEntity>> = _members.asStateFlow()

    // Form fields
    val name = MutableStateFlow("")
    val gender = MutableStateFlow("")
    val age = MutableStateFlow("")
    val category = MutableStateFlow("")
    val relationship = MutableStateFlow("")

    fun loadMembers(familyId: Int) {
        viewModelScope.launch {
            memberRepository.getMembersByFamilyId(familyId).collect { memberList ->
                _members.value = memberList
            }
        }
    }

    fun loadMemberForEdit(memberId: Int) {
        viewModelScope.launch {
            memberRepository.getMemberById(memberId)?.let { member ->
                name.value = member.name
                gender.value = member.gender
                age.value = member.age.toString()
                category.value = member.category
                relationship.value = member.relationship
            }
        }
    }

    fun resetForm() {
        name.value = ""
        gender.value = ""
        age.value = ""
        category.value = ""
        relationship.value = ""
    }

    fun saveMember(familyId: Int, existingId: Int?) {
        viewModelScope.launch {
            val member = MemberEntity(
                id = existingId ?: 0,
                familyId = familyId,
                name = name.value,
                gender = gender.value,
                age = age.value.toIntOrNull() ?: 0,
                category = category.value,
                relationship = relationship.value
            )
            if (existingId != null && existingId != -1) {
                memberRepository.updateMember(member)
            } else {
                memberRepository.insertMember(member)
            }
        }
    }

    fun deleteMember(memberId: Int) {
        viewModelScope.launch {
            memberRepository.deleteMemberById(memberId)
        }
    }
}

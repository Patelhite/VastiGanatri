package com.vastiganatri.app.ui.screens.member

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.data.entity.MemberEntity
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
    val caste = MutableStateFlow("")
    val relationWithHead = MutableStateFlow("")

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
                caste.value = member.caste
                relationWithHead.value = member.relationWithHead
            }
        }
    }

    fun resetForm() {
        name.value = ""
        gender.value = ""
        age.value = ""
        caste.value = ""
        relationWithHead.value = ""
    }

    fun saveMember(familyId: Int, existingId: Int?) {
        viewModelScope.launch {
            val member = MemberEntity(
                id = existingId ?: 0,
                familyId = familyId,
                name = name.value,
                gender = gender.value,
                age = age.value.toIntOrNull() ?: 0,
                caste = caste.value,
                relationWithHead = relationWithHead.value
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

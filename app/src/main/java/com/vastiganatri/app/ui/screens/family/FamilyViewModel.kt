package com.vastiganatri.app.ui.screens.family

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.data.local.entity.FamilyEntity
import com.vastiganatri.app.data.local.relations.FamilyWithMembers
import com.vastiganatri.app.data.repository.FamilyRepository
import com.vastiganatri.app.data.repository.MemberRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FamilyViewModel @Inject constructor(
    private val familyRepository: FamilyRepository,
    private val memberRepository: MemberRepository
) : ViewModel() {

    private val _families = MutableStateFlow<List<FamilyEntity>>(emptyList())
    val families: StateFlow<List<FamilyEntity>> = _families.asStateFlow()

    private val _currentFamily = MutableStateFlow<FamilyWithMembers?>(null)
    val currentFamily: StateFlow<FamilyWithMembers?> = _currentFamily.asStateFlow()

    // Form fields - Basic Information
    val familyNo = MutableStateFlow(0)
    val personCount = MutableStateFlow(0)
    val mainPersonName = MutableStateFlow("")
    val gender = MutableStateFlow("")
    val caste = MutableStateFlow("")

    // Form fields - Housing Details
    val ownership = MutableStateFlow("")
    val numberOfRooms = MutableStateFlow(0)
    val coupleCount = MutableStateFlow(0)
    val bhoNo = MutableStateFlow("")

    // Form fields - Water & Sanitation
    val waterSource = MutableStateFlow("")
    val waterAvailability = MutableStateFlow("")
    val toilet = MutableStateFlow("")
    val sewageType = MutableStateFlow("")
    val wasteDisposal = MutableStateFlow("")
    val bathroom = MutableStateFlow(false)

    // Form fields - Utilities & Kitchen
    val lighting = MutableStateFlow("")
    val kitchen = MutableStateFlow(false)
    val fuel = MutableStateFlow("")

    // Form fields - Assets & Communication
    val radio = MutableStateFlow(false)
    val tv = MutableStateFlow(false)
    val internet = MutableStateFlow(false)
    val computer = MutableStateFlow(false)
    val phoneType = MutableStateFlow("")
    val vehicle = MutableStateFlow("")
    val car = MutableStateFlow(false)

    // Form fields - Other
    val grainsUsed = MutableStateFlow("")

    fun loadFamilies(plotId: Int) {
        viewModelScope.launch {
            familyRepository.getFamiliesByPlotId(plotId).collect { familyList ->
                _families.value = familyList
            }
        }
    }

    fun loadFamilyForEdit(familyId: Int) {
        viewModelScope.launch {
            familyRepository.getFamilyWithMembers(familyId).collect { familyWithMembers ->
                _currentFamily.value = familyWithMembers
                familyWithMembers?.family?.let { family ->
                    familyNo.value = family.familyNo
                    personCount.value = family.personCount
                    mainPersonName.value = family.mainPersonName
                    gender.value = family.gender
                    caste.value = family.caste
                    ownership.value = family.ownership
                    numberOfRooms.value = family.numberOfRooms
                    coupleCount.value = family.coupleCount
                    bhoNo.value = family.bhoNo
                    waterSource.value = family.waterSource
                    waterAvailability.value = family.waterAvailability
                    toilet.value = family.toilet
                    sewageType.value = family.sewageType
                    wasteDisposal.value = family.wasteDisposal
                    bathroom.value = family.bathroom
                    lighting.value = family.lighting
                    kitchen.value = family.kitchen
                    fuel.value = family.fuel
                    radio.value = family.radio
                    tv.value = family.tv
                    internet.value = family.internet
                    computer.value = family.computer
                    phoneType.value = family.phoneType
                    vehicle.value = family.vehicle
                    car.value = family.car
                    grainsUsed.value = family.grainsUsed
                }
            }
        }
    }

    fun resetForm() {
        familyNo.value = 0
        personCount.value = 0
        mainPersonName.value = ""
        gender.value = ""
        caste.value = ""
        ownership.value = ""
        numberOfRooms.value = 0
        coupleCount.value = 0
        bhoNo.value = ""
        waterSource.value = ""
        waterAvailability.value = ""
        toilet.value = ""
        sewageType.value = ""
        wasteDisposal.value = ""
        bathroom.value = false
        lighting.value = ""
        kitchen.value = false
        fuel.value = ""
        radio.value = false
        tv.value = false
        internet.value = false
        computer.value = false
        phoneType.value = ""
        vehicle.value = ""
        car.value = false
        grainsUsed.value = ""
        _currentFamily.value = null
    }

    fun saveFamily(plotId: Int, existingId: Int?) {
        viewModelScope.launch {
            val family = FamilyEntity(
                id = existingId ?: 0,
                plotId = plotId,
                familyNo = familyNo.value,
                personCount = personCount.value,
                mainPersonName = mainPersonName.value,
                gender = gender.value,
                caste = caste.value,
                ownership = ownership.value,
                numberOfRooms = numberOfRooms.value,
                coupleCount = coupleCount.value,
                waterSource = waterSource.value,
                waterAvailability = waterAvailability.value,
                lighting = lighting.value,
                toilet = toilet.value,
                sewageType = sewageType.value,
                wasteDisposal = wasteDisposal.value,
                bathroom = bathroom.value,
                kitchen = kitchen.value,
                fuel = fuel.value,
                radio = radio.value,
                tv = tv.value,
                internet = internet.value,
                computer = computer.value,
                phoneType = phoneType.value,
                vehicle = vehicle.value,
                car = car.value,
                grainsUsed = grainsUsed.value,
                bhoNo = bhoNo.value
            )
            if (existingId != null && existingId != -1) {
                familyRepository.updateFamily(family)
            } else {
                familyRepository.insertFamily(family)
            }
        }
    }

    fun deleteFamily(familyId: Int) {
        viewModelScope.launch {
            familyRepository.deleteFamilyById(familyId)
        }
    }
}

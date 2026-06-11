package com.vastiganatri.app.ui.screens.reports

import android.app.Application
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Environment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vastiganatri.app.data.local.entity.MemberEntity
import com.vastiganatri.app.data.local.relations.PlotWithFamilies
import com.vastiganatri.app.data.repository.FamilyRepository
import com.vastiganatri.app.data.repository.MemberRepository
import com.vastiganatri.app.data.repository.PlotRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val plotRepository: PlotRepository,
    private val familyRepository: FamilyRepository,
    private val memberRepository: MemberRepository,
    private val application: Application
) : ViewModel() {

    private val _allPlotsWithFamilies = MutableStateFlow<List<PlotWithFamilies>>(emptyList())
    val allPlotsWithFamilies: StateFlow<List<PlotWithFamilies>> = _allPlotsWithFamilies.asStateFlow()

    private val _allMembers = MutableStateFlow<List<MemberEntity>>(emptyList())
    val allMembers: StateFlow<List<MemberEntity>> = _allMembers.asStateFlow()

    val totalPlots: StateFlow<Int> = _allPlotsWithFamilies
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalFamilies: StateFlow<Int> = _allPlotsWithFamilies
        .map { plots -> plots.sumOf { it.families.size } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalMembers: StateFlow<Int> = _allMembers
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val maleCount: StateFlow<Int> = _allMembers
        .map { members ->
            members.count {
                it.gender.equals("Male", ignoreCase = true) ||
                it.gender.equals("પુરુષ", ignoreCase = true)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val femaleCount: StateFlow<Int> = _allMembers
        .map { members ->
            members.count {
                it.gender.equals("Female", ignoreCase = true) ||
                it.gender.equals("સ્ત્રી", ignoreCase = true)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val exportStatus = MutableStateFlow<String?>(null)

    private val _isExporting = MutableStateFlow(false)
    val isExporting: StateFlow<Boolean> = _isExporting.asStateFlow()

    init {
        loadAllData()
    }

    private fun loadAllData() {
        viewModelScope.launch {
            plotRepository.getAllPlotsWithFamilies().collect { plots ->
                _allPlotsWithFamilies.value = plots
            }
        }
        viewModelScope.launch {
            memberRepository.getAllMembers().collect { members ->
                _allMembers.value = members
            }
        }
    }

    fun exportToPdf() {
        viewModelScope.launch(Dispatchers.IO) {
            _isExporting.value = true
            try {
                val document = PdfDocument()
                val pageWidth = 595 // A4 width in points
                val pageHeight = 842 // A4 height in points
                val margin = 40f
                val contentWidth = pageWidth - 2 * margin

                val titlePaint = Paint().apply {
                    textSize = 22f
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    color = android.graphics.Color.parseColor("#1565C0")
                    isAntiAlias = true
                }

                val headerPaint = Paint().apply {
                    textSize = 14f
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    color = android.graphics.Color.parseColor("#333333")
                    isAntiAlias = true
                }

                val bodyPaint = Paint().apply {
                    textSize = 11f
                    typeface = Typeface.DEFAULT
                    color = android.graphics.Color.parseColor("#555555")
                    isAntiAlias = true
                }

                val linePaint = Paint().apply {
                    color = android.graphics.Color.parseColor("#CCCCCC")
                    strokeWidth = 1f
                }

                val datePaint = Paint().apply {
                    textSize = 10f
                    color = android.graphics.Color.parseColor("#999999")
                    isAntiAlias = true
                }

                var pageNumber = 1
                var pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                var page = document.startPage(pageInfo)
                var canvas: Canvas = page.canvas
                var yPos = margin + 30f

                // Title
                canvas.drawText("Vasti Ganatri Report", margin, yPos, titlePaint)
                yPos += 25f

                // Date
                val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                canvas.drawText("Generated: ${dateFormat.format(Date())}", margin, yPos, datePaint)
                yPos += 30f

                // Divider line
                canvas.drawLine(margin, yPos, pageWidth - margin, yPos, linePaint)
                yPos += 20f

                // Summary section
                canvas.drawText("Summary Statistics", margin, yPos, headerPaint)
                yPos += 20f

                val plots = _allPlotsWithFamilies.value
                val members = _allMembers.value
                val familyCount = plots.sumOf { it.families.size }

                val summaryItems = listOf(
                    "Total Plots: ${plots.size}",
                    "Total Families: $familyCount",
                    "Total Members: ${members.size}",
                    "Male: ${maleCount.value}",
                    "Female: ${femaleCount.value}"
                )

                summaryItems.forEach { item ->
                    canvas.drawText(item, margin + 16f, yPos, bodyPaint)
                    yPos += 18f
                }

                yPos += 15f
                canvas.drawLine(margin, yPos, pageWidth - margin, yPos, linePaint)
                yPos += 25f

                // Plot-wise details
                canvas.drawText("Plot-wise Details", margin, yPos, headerPaint)
                yPos += 25f

                for (plotWithFamilies in plots) {
                    // Check if we need a new page
                    if (yPos > pageHeight - 100f) {
                        document.finishPage(page)
                        pageNumber++
                        pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                        page = document.startPage(pageInfo)
                        canvas = page.canvas
                        yPos = margin + 20f
                    }

                    val plot = plotWithFamilies.plot
                    canvas.drawText(
                        "Plot: ${plot.lineNo} - Bldg ${plot.buildingNo}",
                        margin,
                        yPos,
                        headerPaint
                    )
                    yPos += 18f

                    for (family in plotWithFamilies.families) {
                        if (yPos > pageHeight - 80f) {
                            document.finishPage(page)
                            pageNumber++
                            pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                            page = document.startPage(pageInfo)
                            canvas = page.canvas
                            yPos = margin + 20f
                        }

                        canvas.drawText(
                            "  Family ${family.familyNo}: ${family.mainPersonName} | " +
                            "Members: ${family.personCount} | Caste: ${family.caste}",
                            margin + 12f,
                            yPos,
                            bodyPaint
                        )
                        yPos += 16f
                    }

                    yPos += 10f
                }

                document.finishPage(page)

                // Save to Downloads folder
                val downloadsDir = Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_DOWNLOADS
                )
                if (!downloadsDir.exists()) downloadsDir.mkdirs()

                val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                val fileName = "VastiGanatri_Report_$timestamp.pdf"
                val file = File(downloadsDir, fileName)

                FileOutputStream(file).use { outputStream ->
                    document.writeTo(outputStream)
                }
                document.close()

                exportStatus.value = file.absolutePath
            } catch (e: Exception) {
                exportStatus.value = "Error: ${e.message}"
            } finally {
                _isExporting.value = false
            }
        }
    }

    fun exportToExcel() {
        viewModelScope.launch(Dispatchers.IO) {
            _isExporting.value = true
            try {
                val workbook = XSSFWorkbook()

                // ─── Header style ───────────────────────────────────────
                val headerStyle = workbook.createCellStyle().apply {
                    val font = workbook.createFont().apply {
                        bold = true
                        fontHeightInPoints = 12
                    }
                    setFont(font)
                }

                // ─── Sheet 1: Summary ───────────────────────────────────
                val summarySheet = workbook.createSheet("Summary")
                val plots = _allPlotsWithFamilies.value
                val members = _allMembers.value
                val familyCount = plots.sumOf { it.families.size }

                var rowIdx = 0
                val titleRow = summarySheet.createRow(rowIdx++)
                titleRow.createCell(0).apply {
                    setCellValue("Vasti Ganatri Report")
                    cellStyle = headerStyle
                }

                val dateRow = summarySheet.createRow(rowIdx++)
                val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                dateRow.createCell(0).setCellValue("Generated: ${dateFormat.format(Date())}")

                rowIdx++ // blank row

                val statsHeader = summarySheet.createRow(rowIdx++)
                statsHeader.createCell(0).apply {
                    setCellValue("Metric")
                    cellStyle = headerStyle
                }
                statsHeader.createCell(1).apply {
                    setCellValue("Value")
                    cellStyle = headerStyle
                }

                val statsData = listOf(
                    "Total Plots" to plots.size,
                    "Total Families" to familyCount,
                    "Total Members" to members.size,
                    "Male Members" to maleCount.value,
                    "Female Members" to femaleCount.value
                )
                statsData.forEach { (label, value) ->
                    val row = summarySheet.createRow(rowIdx++)
                    row.createCell(0).setCellValue(label)
                    row.createCell(1).setCellValue(value.toDouble())
                }

                summarySheet.setColumnWidth(0, 6000)
                summarySheet.setColumnWidth(1, 4000)

                // ─── Sheet 2: Plots ─────────────────────────────────────
                val plotsSheet = workbook.createSheet("Plots")
                rowIdx = 0
                val plotHeaders = listOf(
                    "ID", "Line No", "Building No", "Census House No", "Floor Type",
                    "Wall Type", "Roof Type", "Usage", "Condition", "Families"
                )
                val plotHeaderRow = plotsSheet.createRow(rowIdx++)
                plotHeaders.forEachIndexed { index, header ->
                    plotHeaderRow.createCell(index).apply {
                        setCellValue(header)
                        cellStyle = headerStyle
                    }
                }
                for (plotWithFamilies in plots) {
                    val plot = plotWithFamilies.plot
                    val row = plotsSheet.createRow(rowIdx++)
                    row.createCell(0).setCellValue(plot.id.toDouble())
                    row.createCell(1).setCellValue(plot.lineNo)
                    row.createCell(2).setCellValue(plot.buildingNo)
                    row.createCell(3).setCellValue(plot.censusHouseNo)
                    row.createCell(4).setCellValue(plot.floorType)
                    row.createCell(5).setCellValue(plot.wallType)
                    row.createCell(6).setCellValue(plot.roofType)
                    row.createCell(7).setCellValue(plot.usage)
                    row.createCell(8).setCellValue(plot.condition)
                    row.createCell(9).setCellValue(plotWithFamilies.families.size.toDouble())
                }
                for (i in plotHeaders.indices) {
                    plotsSheet.setColumnWidth(i, 5000)
                }

                // ─── Sheet 3: Families ──────────────────────────────────
                val familiesSheet = workbook.createSheet("Families")
                rowIdx = 0
                val familyHeaders = listOf(
                    "Family No", "Head Name", "Gender", "Caste", "Person Count",
                    "Couple Count", "Ownership", "Rooms", "Water Source",
                    "Toilet", "Lighting", "Phone Type", "Vehicle"
                )
                val familyHeaderRow = familiesSheet.createRow(rowIdx++)
                familyHeaders.forEachIndexed { index, header ->
                    familyHeaderRow.createCell(index).apply {
                        setCellValue(header)
                        cellStyle = headerStyle
                    }
                }
                for (plotWithFamilies in plots) {
                    for (family in plotWithFamilies.families) {
                        val row = familiesSheet.createRow(rowIdx++)
                        row.createCell(0).setCellValue(family.familyNo.toDouble())
                        row.createCell(1).setCellValue(family.mainPersonName)
                        row.createCell(2).setCellValue(family.gender)
                        row.createCell(3).setCellValue(family.caste)
                        row.createCell(4).setCellValue(family.personCount.toDouble())
                        row.createCell(5).setCellValue(family.coupleCount.toDouble())
                        row.createCell(6).setCellValue(family.ownership)
                        row.createCell(7).setCellValue(family.numberOfRooms.toDouble())
                        row.createCell(8).setCellValue(family.waterSource)
                        row.createCell(9).setCellValue(family.toilet)
                        row.createCell(10).setCellValue(family.lighting)
                        row.createCell(11).setCellValue(family.phoneType)
                        row.createCell(12).setCellValue(family.vehicle)
                    }
                }
                for (i in familyHeaders.indices) {
                    familiesSheet.setColumnWidth(i, 4500)
                }

                // ─── Sheet 4: Members ───────────────────────────────────
                val membersSheet = workbook.createSheet("Members")
                rowIdx = 0
                val memberHeaders = listOf(
                    "Name", "Gender", "Age", "Caste", "Relation with Head", "Family ID"
                )
                val memberHeaderRow = membersSheet.createRow(rowIdx++)
                memberHeaders.forEachIndexed { index, header ->
                    memberHeaderRow.createCell(index).apply {
                        setCellValue(header)
                        cellStyle = headerStyle
                    }
                }
                for (member in members) {
                    val row = membersSheet.createRow(rowIdx++)
                    row.createCell(0).setCellValue(member.name)
                    row.createCell(1).setCellValue(member.gender)
                    row.createCell(2).setCellValue(member.age.toDouble())
                    row.createCell(3).setCellValue(member.category)
                    row.createCell(4).setCellValue(member.relationship)
                    row.createCell(5).setCellValue(member.familyId.toDouble())
                }
                for (i in memberHeaders.indices) {
                    membersSheet.setColumnWidth(i, 5000)
                }

                // ─── Save file ──────────────────────────────────────────
                val downloadsDir = Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_DOWNLOADS
                )
                if (!downloadsDir.exists()) downloadsDir.mkdirs()

                val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                val fileName = "VastiGanatri_Report_$timestamp.xlsx"
                val file = File(downloadsDir, fileName)

                FileOutputStream(file).use { outputStream ->
                    workbook.write(outputStream)
                }
                workbook.close()

                exportStatus.value = file.absolutePath
            } catch (e: Exception) {
                exportStatus.value = "Error: ${e.message}"
            } finally {
                _isExporting.value = false
            }
        }
    }

    fun clearExportStatus() {
        exportStatus.value = null
    }
}

package com.vastiganatri.app.ui.navigation

import kotlinx.serialization.Serializable

@Serializable object LoginRoute
@Serializable object DashboardRoute
@Serializable object PlotListRoute
@Serializable data class PlotDetailRoute(val plotId: Int)
@Serializable data class PlotFormRoute(val plotId: Int = -1)
@Serializable data class FamilyListRoute(val plotId: Int)
@Serializable data class FamilyFormRoute(val plotId: Int, val familyId: Int = -1)
@Serializable data class MemberListRoute(val familyId: Int)
@Serializable data class MemberFormRoute(val familyId: Int, val memberId: Int = -1)
@Serializable object ReportsRoute

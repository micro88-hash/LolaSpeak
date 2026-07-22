package com.lolaspeak.lolaspeak.modules.recent.model

data class RecentActivityItem(
    val id: Int = 0,
    var name: String = "",
    var nameResId: Int = 0,
    val kind: RecentActivityKind? = null,
    var header: String = "",
    var headerResId: Int = 0,
    var imageUrl: String? = "",
    val isDateItem: Boolean = false,
    val dateGroup: RecentPeriodKind? = null,
    val available: Boolean = false
)

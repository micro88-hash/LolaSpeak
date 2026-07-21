package com.lolaspeak.lolaspeak.database.entity.journey

import androidx.room.ColumnInfo

data class JourneyFlowVersionResponse(
    @ColumnInfo("use_both_flow")
    val useBothFlows: Boolean,
    @ColumnInfo("current_flow")
    val currentFlow: String?
)

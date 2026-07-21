package com.lolaspeak.lolaspeak.database.entity.firstlaunch

import androidx.room.ColumnInfo

data class GrammarTestDataResponse(
    @ColumnInfo("grammar_test")
    val grammarTest: List<GrammarTestItem>
)

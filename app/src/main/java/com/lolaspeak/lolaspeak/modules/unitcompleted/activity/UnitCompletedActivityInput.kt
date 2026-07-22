package com.lolaspeak.lolaspeak.modules.unitcompleted.activity

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage

interface UnitCompletedActivityInput {

    fun close(): Unit
    fun shareAchievement(shareImageUrl: String): Unit
    fun displayViewPager(pages: List<UnitCompletedPage>): Unit
}

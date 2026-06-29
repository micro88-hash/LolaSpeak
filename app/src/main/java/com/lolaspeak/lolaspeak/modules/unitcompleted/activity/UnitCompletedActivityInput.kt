package com.lolaspeak.lolaspeak.modules.unitcompleted.activity

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import java.util.List
interface UnitCompletedActivityInput {

    fun close(): Unit
    fun displayViewPager(pages: List<UnitCompletedPage>): Unit
    fun shareAchievement(shareImageUrl: String): Unit
}

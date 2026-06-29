package com.lolaspeak.lolaspeak.modules.unitcompleted.presenter

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import java.util.List
interface UnitCompletedPresenterInput {

    fun close(): Unit
    fun presentViewPager(pages: List<UnitCompletedPage>): Unit
    fun shareAchievement(shareImageUrl: String): Unit
}

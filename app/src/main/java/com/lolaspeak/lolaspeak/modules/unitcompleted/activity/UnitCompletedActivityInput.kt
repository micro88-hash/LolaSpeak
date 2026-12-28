package com.lolaspeak.lolaspeak.modules.unitcompleted.activity

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage

interface UnitCompletedActivityInput {

    fun close(): Unit
    fun displayViewPager(pages: List<UnitCompletedPage>): Unit
}

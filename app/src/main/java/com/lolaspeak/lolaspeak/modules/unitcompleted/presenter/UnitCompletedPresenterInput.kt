package com.lolaspeak.lolaspeak.modules.unitcompleted.presenter

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage

interface UnitCompletedPresenterInput {
    fun close()
    fun presentViewPager(pages: List<UnitCompletedPage>)
}

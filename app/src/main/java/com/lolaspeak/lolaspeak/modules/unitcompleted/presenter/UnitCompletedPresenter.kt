package com.lolaspeak.lolaspeak.modules.unitcompleted.presenter

import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivityInput
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import java.lang.ref.WeakReference

class UnitCompletedPresenter(
    private val activity: WeakReference<UnitCompletedActivityInput>
) : UnitCompletedPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun shareAchievement(shareImageUrl: String) {
        activity.get()?.shareAchievement(shareImageUrl)
    }

    override fun presentViewPager(pages: List<UnitCompletedPage>) {
        activity.get()?.displayViewPager(pages)
    }
}

package com.lolaspeak.lolaspeak.modules.unitcompleted.presenter

import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivityInput
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import java.lang.ref.WeakReference
import java.util.List
class UnitCompletedPresenter : UnitCompletedPresenterInput {
    private var xi: ,
    fun UnitCompletedPresenter(activity: WeakReference<UnitCompletedActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val unitCompletedActivityInput: UnitCompletedActivityInput = activity.get()
        if (unitCompletedActivityInput != null) {
        unitCompletedActivityInput.close()
    }
    fun shareAchievement(shareImageUrl: String): Unit {
        val unitCompletedActivityInput: UnitCompletedActivityInput = activity.get()
        if (unitCompletedActivityInput != null) {
        unitCompletedActivityInput.shareAchievement(shareImageUrl)
    }
    fun presentViewPager(pages: List<UnitCompletedPage>): Unit {
        val unitCompletedActivityInput: UnitCompletedActivityInput = activity.get()
        if (unitCompletedActivityInput != null) {
        unitCompletedActivityInput.displayViewPager(pages)
    }
}

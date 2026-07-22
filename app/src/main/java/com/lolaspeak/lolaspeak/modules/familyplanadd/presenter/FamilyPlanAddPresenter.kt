package com.lolaspeak.lolaspeak.modules.familyplanadd.presenter

import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
import java.lang.ref.WeakReference

class FamilyPlanAddPresenter(
    private val activity: WeakReference<FamilyPlanAddActivityInput>
) : FamilyPlanAddPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentSendButtonState(enabled: Boolean) {
        activity.get()?.displaySendButtonState(enabled)
    }

    override fun presentButtonLoader(visible: Boolean) {
        activity.get()?.displayButtonLoader(visible)
    }

    override fun presentIncorrectEmailBanner() {
        activity.get()?.displayIncorrectEmailBanner()
    }

    override fun presentHideKeyboard() {
        activity.get()?.displayHideKeyboard()
    }
}

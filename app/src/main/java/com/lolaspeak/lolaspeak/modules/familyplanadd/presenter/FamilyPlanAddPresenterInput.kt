package com.lolaspeak.lolaspeak.modules.familyplanadd.presenter

interface FamilyPlanAddPresenterInput {
    fun close()
    fun presentSendButtonState(enabled: Boolean)
    fun presentButtonLoader(visible: Boolean)
    fun presentIncorrectEmailBanner()
    fun presentHideKeyboard()
}

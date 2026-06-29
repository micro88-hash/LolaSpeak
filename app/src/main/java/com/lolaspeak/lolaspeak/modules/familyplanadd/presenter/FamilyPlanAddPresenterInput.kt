package com.lolaspeak.lolaspeak.modules.familyplanadd.presenter



interface FamilyPlanAddPresenterInput {

    fun close(): Unit
    fun presentButtonLoader(visible: Boolean): Unit
    fun presentHideKeyboard(): Unit
    fun presentIncorrectEmailBanner(): Unit
    fun presentSendButtonState(enabled: Boolean): Unit
}

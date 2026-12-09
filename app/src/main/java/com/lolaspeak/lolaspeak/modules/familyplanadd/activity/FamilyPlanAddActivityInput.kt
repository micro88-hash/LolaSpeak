package com.lolaspeak.lolaspeak.modules.familyplanadd.activity

interface FamilyPlanAddActivityInput {
    fun close()
    fun displaySendButtonState(enabled: Boolean)
    fun displayButtonLoader(visible: Boolean)
    fun displayIncorrectEmailBanner()
    fun displayHideKeyboard()
}

package com.lolaspeak.lolaspeak.modules.familyplanadd.activity



interface FamilyPlanAddActivityInput {

    fun close(): Unit
    fun displayButtonLoader(visible: Boolean): Unit
    fun displayHideKeyboard(): Unit
    fun displayIncorrectEmailBanner(): Unit
    fun displaySendButtonState(enabled: Boolean): Unit
}

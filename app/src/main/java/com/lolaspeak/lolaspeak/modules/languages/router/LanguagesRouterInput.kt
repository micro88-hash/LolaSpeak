package com.lolaspeak.lolaspeak.modules.languages.router



interface LanguagesRouterInput {

    fun close(): Unit
    fun openMainActivity(isFirstStart: Boolean): Unit
}

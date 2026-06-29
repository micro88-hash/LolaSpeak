package com.lolaspeak.lolaspeak.modules.englishlevel.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
interface EnglishLevelInteractorInput {

    fun applySelectedEnglishLevel(): Unit
    fun initialize(): Unit
    fun requestToClose(): Unit
    fun selectEnglishLevel(selectedEnglishLevel: EnglishLevel): Unit
}

package com.lolaspeak.lolaspeak.modules.englishlevel.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

interface EnglishLevelInteractorInput {
    fun initialize()
    fun requestToClose()
    fun selectEnglishLevel(selectedEnglishLevel: EnglishLevel)
    fun applySelectedEnglishLevel()
}

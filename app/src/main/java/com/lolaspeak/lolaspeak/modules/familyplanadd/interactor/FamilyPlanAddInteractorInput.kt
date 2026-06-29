package com.lolaspeak.lolaspeak.modules.familyplanadd.interactor



interface FamilyPlanAddInteractorInput {

    fun close(): Unit
    fun requestAddAccount(text: String): Unit
}

package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor

import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount

interface FamilyPlanListInteractorInput {
    fun close()
    fun initialize()
    fun requestDeleteAccount(account: FamilyPlanAccount)
    fun requestAddAccount()
}

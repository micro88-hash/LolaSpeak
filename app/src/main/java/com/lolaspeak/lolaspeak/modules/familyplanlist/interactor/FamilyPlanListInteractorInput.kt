package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor

import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
interface FamilyPlanListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestAddAccount(): Unit
    fun requestDeleteAccount(account: FamilyPlanAccount): Unit
}

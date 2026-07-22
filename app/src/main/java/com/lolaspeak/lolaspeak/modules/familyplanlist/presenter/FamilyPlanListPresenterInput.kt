package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount

interface FamilyPlanListPresenterInput {
    fun close()
    fun presentLoaderState(visible: Boolean)
    fun presentAccountIcons(accountIcons: List<FamilyPlanAccountIcon>)
    fun presentUsageText(usedAmount: Int, totalAmount: Int)
    fun presentAccountItems(accounts: List<FamilyPlanAccount>)
    fun presentAddButtonState(enabled: Boolean)
    fun presentAddAccount()
}

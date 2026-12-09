package com.lolaspeak.lolaspeak.modules.familyplanlist.activity

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount

interface FamilyPlanListActivityInput {
    fun close()
    fun displayAddButtonState(enabled: Boolean)
    fun displayLoaderState(visible: Boolean)
    fun displayAccountIcons(accountIcons: List<FamilyPlanAccountIcon>)
    fun displayAccountItems(accounts: List<FamilyPlanAccount>)
    fun displayUsageText(usedAmount: Int, totalAmount: Int)
    fun displayAddAccount()
}

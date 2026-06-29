package com.lolaspeak.lolaspeak.modules.paywall.router



interface PaywallRouterInput {

    fun closeActivity(): Unit
    fun openLanguagesActivity(): Unit
    fun openPrivacyPolicy(): Unit
    fun openTermsAndConditions(): Unit
}

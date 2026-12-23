package com.lolaspeak.lolaspeak.modules.paywall.router

interface PaywallRouterInput {
    fun closeActivity()
    fun openFirstLaunchLanguage()
    fun openPrivacyPolicy()
    fun openTermsAndConditions()
}

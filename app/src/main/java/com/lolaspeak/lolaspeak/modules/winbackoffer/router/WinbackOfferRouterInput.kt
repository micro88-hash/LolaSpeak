package com.lolaspeak.lolaspeak.modules.winbackoffer.router



interface WinbackOfferRouterInput {

    fun close(): Unit
    fun openPrivacyPolicy(): Unit
    fun openTermsAndConditions(): Unit
}

package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface WinbackOfferInteractorInput {
    fun close()
    fun initialize()
    fun requestFeedbackScreen()
    fun reasonTextChanged(text: String)
    fun reasonSelected(model: UserComplaintReasonItem)
    fun requestSubscriptionScreen()
    fun requestPrivacyPolicy()
    fun requestTermsAndConditions()
    fun requestPayment(activity: Activity)
    fun trackCloseEvent()
}

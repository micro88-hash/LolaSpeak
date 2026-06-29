package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
interface WinbackOfferInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun reasonSelected(model: UserComplaintReasonItem): Unit
    fun reasonTextChanged(text: String): Unit
    fun requestFeedbackScreen(): Unit
    fun requestPayment(activity: Activity): Unit
    fun requestPrivacyPolicy(): Unit
    fun requestSubscriptionScreen(): Unit
    fun requestTermsAndConditions(): Unit
    fun trackCloseEvent(): Unit
}

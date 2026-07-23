package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface CancelSubscriptionInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun reasonSelected(model: UserComplaintReasonItem): Unit
    fun reasonTextChanged(text: String): Unit
    fun requestContinue(): Unit
    fun continueCancellation(): Unit
    fun requestGooglePlayStartScreen(): Unit
}

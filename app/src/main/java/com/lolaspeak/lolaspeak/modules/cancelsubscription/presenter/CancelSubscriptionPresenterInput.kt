package com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface CancelSubscriptionPresenterInput {

    fun close(): Unit
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun presentContinueButtonState(enabled: Boolean): Unit
    fun presentConfirmationAlert(): Unit
    fun presentStoreInstructions(): Unit
    fun presentWebInstructions(): Unit
    fun presentGooglePlayStartScreen(): Unit
}

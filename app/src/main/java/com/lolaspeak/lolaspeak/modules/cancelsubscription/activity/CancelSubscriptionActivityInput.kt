package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface CancelSubscriptionActivityInput {

    fun close(): Unit
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun displayContinueButtonState(enabled: Boolean): Unit
    fun displayConfirmationAlert(): Unit
    fun displayStoreInstructions(): Unit
    fun displayWebInstructions(): Unit
    fun displayGooglePlayStartScreen(): Unit
}

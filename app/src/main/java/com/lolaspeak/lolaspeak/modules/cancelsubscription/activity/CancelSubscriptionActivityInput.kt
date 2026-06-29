package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.util.List
interface CancelSubscriptionActivityInput {

    fun close(): Unit
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun displayConfirmationAlert(): Unit
    fun displayContinueButtonState(enabled: Boolean): Unit
    fun displayGooglePlayStartScreen(): Unit
    fun displayStoreInstructions(): Unit
    fun displayWebInstructions(): Unit
}

package com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.util.List
interface CancelSubscriptionPresenterInput {

    fun close(): Unit
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit
    fun presentConfirmationAlert(): Unit
    fun presentContinueButtonState(enabled: Boolean): Unit
    fun presentGooglePlayStartScreen(): Unit
    fun presentStoreInstructions(): Unit
    fun presentWebInstructions(): Unit
}

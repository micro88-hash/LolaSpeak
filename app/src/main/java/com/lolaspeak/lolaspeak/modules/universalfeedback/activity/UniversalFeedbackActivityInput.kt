package com.lolaspeak.lolaspeak.modules.universalfeedback.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.util.List
interface UniversalFeedbackActivityInput {

    fun close(): Unit
    fun displayActivityResult(): Unit
    fun displayContinueButtonState(enabled: Boolean): Unit
    fun displayNoComplaintReasons(): Unit
    fun displayUserComplaintReasons(reasons: List<UserComplaintReasonItem>): Unit
}

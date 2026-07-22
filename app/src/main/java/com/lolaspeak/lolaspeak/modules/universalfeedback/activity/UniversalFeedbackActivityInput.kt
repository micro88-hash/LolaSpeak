package com.lolaspeak.lolaspeak.modules.universalfeedback.activity

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface UniversalFeedbackActivityInput {

    fun close()
    fun displayUserComplaintReasons(reasons: List<UserComplaintReasonItem>)
    fun displayNoComplaintReasons()
    fun displayContinueButtonState(enabled: Boolean)
    fun displayActivityResult()
}

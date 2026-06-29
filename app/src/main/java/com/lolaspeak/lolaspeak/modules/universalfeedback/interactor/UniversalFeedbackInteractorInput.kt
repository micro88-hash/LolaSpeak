package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
interface UniversalFeedbackInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun reasonSelected(model: UserComplaintReasonItem): Unit
    fun reasonTextChanged(text: String): Unit
    fun sendFeedback(): Unit
}

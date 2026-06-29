package com.lolaspeak.lolaspeak.networking.model.feedbacks

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class CourseFeedbackRequestData(
    @SerializedName("course")
    val courseId: Int,
    val rate: Integer,
    val text: String
)

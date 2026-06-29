package com.lolaspeak.lolaspeak.networking.model.progress

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
data class CourseCompletedInfo(
    @SerializedName("course_passed")
    val coursePassed: Boolean
)

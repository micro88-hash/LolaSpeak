package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class FirstLaunchResponse(
    val reviews: List<OnboardingReview>,
    val topics: List<Topic>
)

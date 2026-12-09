package com.lolaspeak.lolaspeak.networking.model.firstlaunch


data class FirstLaunchResponse(
    val topics: List<Topic>,
    val reviews: List<OnboardingReview>
)

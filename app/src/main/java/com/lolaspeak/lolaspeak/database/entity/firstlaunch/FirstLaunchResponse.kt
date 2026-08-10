package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class FirstLaunchResponse(
    val topics: List<Topic>,
    val reviews: List<OnboardingReview>
)

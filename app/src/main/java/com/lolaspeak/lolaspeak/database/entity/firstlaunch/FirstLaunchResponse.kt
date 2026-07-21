package com.lolaspeak.lolaspeak.database.entity.firstlaunch


data class FirstLaunchResponse(
    val reviews: List<OnboardingReview>,
    val topics: List<Topic>
)

package com.lolaspeak.lolaspeak.modules.shortonboarding.model

object ShortOnboardingHelper {
    // "AI-powered speaking practice", "Improve Your Pronunciation" and "Progress & Grow" are removed from the intro.
    val screensScenarioBase: List<ShortOnboardingPageType> = listOf(
        ShortOnboardingPageType.GET_FEEDBACK,
        ShortOnboardingPageType.LEARN_NEW_WORDS,
        ShortOnboardingPageType.EXERCISE_YOUR_BRAIN,
        ShortOnboardingPageType.WHAT_YOU_GET,
        ShortOnboardingPageType.FREE_TRIAL_ENABLED
    )

    fun getScreenScenario(): List<ShortOnboardingPageType> = screensScenarioBase
}

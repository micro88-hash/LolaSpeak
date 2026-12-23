package com.lolaspeak.lolaspeak.modules.shortonboarding.model

object ShortOnboardingHelper {
    // AI_POWERED ("AI-powered speaking practice"), IMPROVE_PRONUNCIATION and PROGRESS_GROW are removed from the
    // intro: put them back in this list (their pages are still in the code) to show them again.
    val screensScenarioBase: List<ShortOnboardingPageType> = listOf(
        ShortOnboardingPageType.GET_FEEDBACK,
        ShortOnboardingPageType.LEARN_NEW_WORDS,
        ShortOnboardingPageType.EXERCISE_YOUR_BRAIN,
        ShortOnboardingPageType.WHAT_YOU_GET,
        ShortOnboardingPageType.FREE_TRIAL_ENABLED
    )

    fun getScreenScenario(): List<ShortOnboardingPageType> = screensScenarioBase
}

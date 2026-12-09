package com.lolaspeak.lolaspeak.modules.shortonboarding.model

object ShortOnboardingHelper {
    val screensScenarioBase: List<ShortOnboardingPageType> = listOf(
        ShortOnboardingPageType.AI_POWERED,
        ShortOnboardingPageType.GET_FEEDBACK,
        ShortOnboardingPageType.LEARN_NEW_WORDS,
        ShortOnboardingPageType.IMPROVE_PRONUNCIATION,
        ShortOnboardingPageType.PROGRESS_GROW,
        ShortOnboardingPageType.EXERCISE_YOUR_BRAIN,
        ShortOnboardingPageType.WHAT_YOU_GET,
        ShortOnboardingPageType.FREE_TRIAL_ENABLED
    )

    fun getScreenScenario(): List<ShortOnboardingPageType> = screensScenarioBase
}

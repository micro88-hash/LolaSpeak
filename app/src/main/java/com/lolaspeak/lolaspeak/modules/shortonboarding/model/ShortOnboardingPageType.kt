package com.lolaspeak.lolaspeak.modules.shortonboarding.model

enum class ShortOnboardingPageType(
    /** Videos of the OBB (video/<name>.mp4); "" for none. */
    val bgVideo: String,
    val loopVideo: String
) {
    GET_FEEDBACK("short_onboarding_speaking", "short_onboarding_speaking_loop"),
    LEARN_NEW_WORDS("short_onboarding_words", "short_onboarding_words_loop"),
    EXERCISE_YOUR_BRAIN("short_onboarding_brain", "short_onboarding_brain_loop"),
    WHAT_YOU_GET("", ""),
    FREE_TRIAL_ENABLED("", "")
}

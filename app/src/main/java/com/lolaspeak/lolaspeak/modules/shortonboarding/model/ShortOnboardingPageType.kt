package com.lolaspeak.lolaspeak.modules.shortonboarding.model

import androidx.annotation.RawRes
import com.lolaspeak.lolaspeak.R

enum class ShortOnboardingPageType(
    @RawRes val bgVideoResId: Int,
    @RawRes val loopVideoResId: Int
) {
    GET_FEEDBACK(R.raw.short_onboarding_speaking, R.raw.short_onboarding_speaking_loop),
    LEARN_NEW_WORDS(R.raw.short_onboarding_words, R.raw.short_onboarding_words_loop),
    EXERCISE_YOUR_BRAIN(R.raw.short_onboarding_brain, R.raw.short_onboarding_brain_loop),
    WHAT_YOU_GET(0, 0),
    FREE_TRIAL_ENABLED(0, 0)
}

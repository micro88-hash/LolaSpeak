package com.lolaspeak.lolaspeak.modules.shortonboarding.model

import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class ShortOnboardingPageType {
    AI_POWERED("AI_POWERED", 0, R.raw.short_onboarding_ai_powered, R.raw.short_onboarding_ai_powered_loop),
    GET_FEEDBACK("GET_FEEDBACK", 1, R.raw.short_onboarding_speaking, R.raw.short_onboarding_speaking_loop),
    LEARN_NEW_WORDS("LEARN_NEW_WORDS", 2, R.raw.short_onboarding_words, R.raw.short_onboarding_words_loop),
    IMPROVE_PRONUNCIATION("IMPROVE_PRONUNCIATION", 3, R.raw.short_onboarding_pronunciation, R.raw.short_onboarding_pronunciation_loop),
    PROGRESS_GROW("PROGRESS_GROW", 4, R.raw.short_onboarding_progress_grow, R.raw.short_onboarding_progress_grow_loop),
    EXERCISE_YOUR_BRAIN("EXERCISE_YOUR_BRAIN", 5, R.raw.short_onboarding_brain, R.raw.short_onboarding_brain_loop),
    WHAT_YOU_GET("WHAT_YOU_GET", 6, 0, 0),
    FREE_TRIAL_ENABLED("FREE_TRIAL_ENABLED", 7, 0, 0)

}

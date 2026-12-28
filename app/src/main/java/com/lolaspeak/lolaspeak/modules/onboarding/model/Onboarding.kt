package com.lolaspeak.lolaspeak.modules.onboarding.model

import com.lolaspeak.lolaspeak.R

enum class Onboarding {
    INTRO,
    REVIEW;

    private var episodeItem: OnboardingEpisodeItem? = null

    fun setData(episodeItem: OnboardingEpisodeItem) {
        this.episodeItem = episodeItem
    }

    val data: OnboardingEpisodeItem
        get() = episodeItem!!

    fun fullDuration(): Int {
        return ((INTRO.data.duration + REVIEW.data.duration) * 1000.0f).toInt()
    }

    val timeOffset: Int
        get() {
            return when (this) {
                REVIEW -> (INTRO.data.duration * 1000.0f).toInt()
                INTRO -> 0
            }
        }

    /** Video of the OBB (video/<name>.mp4). */
    val fileName: String
        get() {
            return when (this) {
                INTRO -> "onboarding_intro"
                REVIEW -> "onboarding_review"
            }
        }

    companion object {
        @JvmStatic
        fun introMapToReview(map: HashMap<Int, String>, offset: Int): HashMap<Int, String> {
            val result = HashMap<Int, String>()
            val iterator = map.keys.iterator()
            while (iterator.hasNext()) {
                val keyValue = iterator.next()
                result.put(keyValue - offset, map[keyValue]!!)
            }
            return result
        }
    }
}

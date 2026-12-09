package com.lolaspeak.lolaspeak.modules.onboarding.model

class OnboardingEpisode {
    var backgroundImage: String? = null
    var courseId: String? = null
    var description: String? = null
    var description_localized_strings: Map<String, String>? = null
    var duration: Float = 0f
    var episodeCoverImage_80_124: String? = null
    var id: String? = null
    var name: String? = null
    var nativeVideo: String? = null
    var nextEpisodeImage: String? = null
    var originalSoundTrack: String? = null
    var originalSoundtrackWithoutNative: String? = null
    var timeline: List<OnboardingSegment>? = null
    var timeline_localized_strings: Map<String, List<String>>? = null
    var tipsCount: Int = 0
    var tipsWithProgress: Int = 0
    var todayImageCover: String? = null
    var video: String? = null
    var videoCover: String? = null
    var availableForFree: Boolean? = false
    var pronunciationPassed: Boolean = false
    var pronunciationScore: Int = 0
    var readAndSpeakOnly: Boolean = false

    fun localize(language: String): OnboardingEpisode {
        return localize(language, false)
    }

    fun localize(language: String, copySourceToTarget: Boolean): OnboardingEpisode {
        val localizedDescription = description_localized_strings!![language]
        if (localizedDescription != null) {
            description = localizedDescription
        }
        val localizedStrings = timeline_localized_strings
        if (localizedStrings != null) {
            val localizedTimeline = localizedStrings[language]
            if (localizedTimeline != null && localizedTimeline.size == timeline!!.size) {
                var i = 0
                while (i < timeline!!.size) {
                    timeline!![i].subtitlesTarget = localizedTimeline[i]
                    if (copySourceToTarget) {
                        timeline!![i].subtitlesSource = localizedTimeline[i]
                    }
                    i++
                }
            }
        }
        return this
    }
}

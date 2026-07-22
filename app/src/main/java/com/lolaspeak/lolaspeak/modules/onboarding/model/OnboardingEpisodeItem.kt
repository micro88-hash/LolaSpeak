package com.lolaspeak.lolaspeak.modules.onboarding.model

class OnboardingEpisodeItem(
    episode: OnboardingEpisode
) {
    var backgroundImage: String? = null
    var courseId: String? = null
    var description: String? = null
    var duration: Float = 0f
    var episodeCoverImage_80_124: String? = null
    var id: String? = null
    var name: String? = null
    var nextEpisodeImage: String? = null
    var originalSoundTrack: String? = null
    var originalSoundtrackWithoutNative: String? = null
    var timeline: List<OnboardingSegmentItem> = ArrayList()
    var tipsCount: Int = 0
    var tipsWithProgress: Int = 0
    var video: String? = null
    var finished: Boolean = false
    var quality: Int = -1
    var tipsPassed: Boolean = false
    var hasRecordingFiles: Boolean = false
    var pronunciationPassed: Boolean = false
    var pronunciationScore: Int = 0
    var readAndSpeakOnly: Boolean = false

    init {
        video = episode.video
        id = episode.id
        name = episode.name
        backgroundImage = episode.backgroundImage
        courseId = episode.courseId
        duration = episode.duration
        timeline = OnboardingSegmentItem.createList(episode.timeline)
        originalSoundTrack = episode.originalSoundTrack
        description = episode.description
        episodeCoverImage_80_124 = episode.episodeCoverImage_80_124
        nextEpisodeImage = episode.nextEpisodeImage
        originalSoundtrackWithoutNative = episode.originalSoundtrackWithoutNative
        tipsCount = episode.tipsCount
        tipsWithProgress = episode.tipsWithProgress
        pronunciationPassed = episode.pronunciationPassed
        pronunciationScore = episode.pronunciationScore
        readAndSpeakOnly = episode.readAndSpeakOnly
    }

    fun getPhrasesOffset(wizardId: String): Int {
        var found: OnboardingSegmentItem? = null
        for (segment in timeline) {
            if (segment.wizardID!!.equals(wizardId)) {
                found = segment
                break
            }
        }
        if (found != null) {
            return timeline.indexOf(found)
        }
        return 0
    }
}

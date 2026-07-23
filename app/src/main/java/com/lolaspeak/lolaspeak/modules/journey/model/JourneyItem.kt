package com.lolaspeak.lolaspeak.modules.journey.model

data class JourneyItem(
    val type: JourneyItemType,
    var state: JourneyItemState,
    val coverImage: String = "",
    val coverVideo: String = "",
    val largePreviewImage: String = "",
    val largePreviewVideo: String = "",
    val id: Int = 0,
    val itemId: Int = 0,
    val unitId: Int = 0,
    val courseId: Int? = null,
    var trailType: JourneyItemTrailType = JourneyItemTrailType.STRAIGHT,
    val unitNumber: Int = 0,
    val unitName: String = "",
    val sectionNumber: Int = 0,
    val sectionName: String = "",
    var position: Int = 0,
    val isLoscarMode: Boolean = false,
    val englishLevel: String = "",
    val isGuidedSpeaking: Boolean = false,
    var started: Boolean = false,
    val useReadAndSpeakMode: Boolean = false,
    val improveEpisodesPronunciation: Boolean = false,
    var showChangeFilter: Boolean = false
)

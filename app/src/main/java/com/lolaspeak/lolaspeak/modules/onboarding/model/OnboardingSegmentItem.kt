package com.lolaspeak.lolaspeak.modules.onboarding.model

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.regex.Pattern

class OnboardingSegmentItem(
    segment: OnboardingSegment
) {
    var endTime: String? = null
    var hiddenWords: String? = null
    var id: String? = null
    var listenAndSpeak: String? = null
    var recognition: Boolean = false
    var startTime: String? = null
    var subtitleAudio: String? = null
    var subtitlesSource: String? = null
    var subtitlesTarget: String? = null
    var wizardID: String? = null
    var startMilliseconds: Int = 0
    var endMilliseconds: Int = 0

    init {
        id = segment.id
        startTime = segment.startTime
        endTime = segment.endTime
        recognition = segment.recognition
        subtitlesSource = segment.subtitlesSource
        subtitlesTarget = segment.subtitlesTarget
        startMilliseconds = getMillisecondsOfStartTime()
        endMilliseconds = getMillisecondsOfEndTime()
        wizardID = segment.wizardID
        if (segment.listenAndSpeak != null) {
            listenAndSpeak = segment.listenAndSpeak
        } else {
            listenAndSpeak = ""
        }
        if (segment.hiddenWords != null) {
            hiddenWords = segment.hiddenWords
        } else {
            hiddenWords = ""
        }
        if (segment.subtitleAudio == null) {
            subtitleAudio = ""
        } else {
            subtitleAudio = segment.subtitleAudio
        }
    }

    fun getHiddenWordsIndexes(practiceMode: PracticeMode): List<WordIndex> {
        val result = ArrayList<WordIndex>()
        val hiddenWordList: List<String>
        if (practiceMode == PracticeMode.LISTEN_SPEAK) {
            hiddenWordList = listenAndSpeak!!.lowercase().replace("’", "'").split(",")
        } else {
            hiddenWordList = hiddenWords!!.lowercase().replace("’", "'").split(",")
        }
        val sourceWords = subtitlesSource!!.lowercase().replace("’", "'").split(" ")
        for (word in hiddenWordList) {
            val pattern = Pattern.compile("(\\W|^)(" + word.trim() + ")(\\W|$)")
            var offset = 0
            var i = 0
            while (i < sourceWords.size) {
                if (pattern.matcher(sourceWords[i]).matches()) {
                    if (subtitlesSource!!.length > sourceWords[i].length + offset) {
                        result.add(WordIndex(offset, sourceWords[i].length + offset + 1))
                    } else if (subtitlesSource!!.length == sourceWords[i].length + offset) {
                        result.add(WordIndex(offset, sourceWords[i].length + offset))
                    }
                }
                val length: Int
                if (i == 0) {
                    length = sourceWords[i].length
                } else {
                    length = sourceWords[i].length + 1
                }
                offset += length
                i++
            }
        }
        return result
    }

    companion object {
        @JvmStatic
        fun createList(segments: List<OnboardingSegment>?): List<OnboardingSegmentItem> {
            if (segments == null) {
                return ArrayList()
            }
            val result = ArrayList<OnboardingSegmentItem>()
            for (segment in segments) {
                result.add(OnboardingSegmentItem(segment))
            }
            return result
        }
    }

    @Throws(IllegalArgumentException::class)
    private fun getMillisecondsOfStartTime(): Int {
        val time = startTime
        if (time == null || time.isEmpty()) {
            throw IllegalArgumentException("Start time must not be null.")
        }
        val parts = startTime!!.split(":")
        if (parts.size != 3) {
            throw IllegalArgumentException("Illegal format on start time.")
        }
        var fractionParts = parts[2].split(",")
        if (fractionParts.size != 2) {
            fractionParts = parts[2].split("\\.")
        }
        if (fractionParts.size != 2) {
            throw IllegalArgumentException("Illegal format on start time.")
        }
        return Integer.parseInt(parts[0]) * 3600000 +
            Integer.parseInt(parts[1]) * 60000 +
            Integer.parseInt(fractionParts[0]) * 1000 +
            Integer.parseInt(fractionParts[1])
    }

    @Throws(IllegalArgumentException::class)
    private fun getMillisecondsOfEndTime(): Int {
        val time = endTime
        if (time == null || time.isEmpty()) {
            throw IllegalArgumentException("End time must not be null.")
        }
        val parts = endTime!!.split(":")
        if (parts.size != 3) {
            throw IllegalArgumentException("Illegal format on end time.")
        }
        var fractionParts = parts[2].split(",")
        if (fractionParts.size != 2) {
            fractionParts = parts[2].split("\\.")
        }
        if (fractionParts.size != 2) {
            throw IllegalArgumentException("Illegal format on end time.")
        }
        return Integer.parseInt(parts[0]) * 3600000 +
            Integer.parseInt(parts[1]) * 60000 +
            Integer.parseInt(fractionParts[0]) * 1000 +
            Integer.parseInt(fractionParts[1])
    }
}

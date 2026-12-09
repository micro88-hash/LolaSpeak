package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.Objects
import java.util.regex.Pattern

class SubtitlesService(
    private val language: String,
    private val callback: Callback
) {

    fun interface Callback {
        fun onVisibleSubtitlesUpdate(subtitles: Subtitles)
    }

    private var subtitlesEnabled = false
    private var translationSubtitlesEnabled = false
    private var practiceMode = PracticeMode.READ_SPEAK
    private var subtitles = Subtitles.empty()

    @Deprecated("")
    private fun getFullPhraseIndices(): List<WordIndex> {
        val result = ArrayList<WordIndex>()
        val cleanedWords = subtitles.original
            .lowercase()
            .replace(Regex(","), "")
            .replace(Regex("\\."), "")
            .replace(Regex("!"), "")
            .replace(Regex("\u2019"), "'")
            .replace(Regex("\\?"), "")
            .replace(Regex("\\("), "")
            .replace(Regex("\\)"), "")
            .split(Regex(" "))
            .toTypedArray()
        val originalWords = subtitles.original
            .lowercase()
            .replace(Regex("\u2019"), "'")
            .split(Regex(" "))
            .toTypedArray()
        for (word in cleanedWords) {
            val pattern = Pattern.compile("(\\W|^)(" + word.trim() + ")(\\W|$)")
            var offset = 0
            for (i in originalWords.indices) {
                if (pattern.matcher(originalWords[i]).matches()) {
                    if (subtitles.original.length > originalWords[i].length + offset) {
                        result.add(WordIndex(offset, originalWords[i].length + offset + 1))
                    } else if (subtitles.original.length == originalWords[i].length + offset) {
                        result.add(WordIndex(offset, originalWords[i].length + offset))
                    }
                }
                offset += if (i == 0) {
                    originalWords[i].length
                } else {
                    originalWords[i].length + 1
                }
            }
        }
        return result
    }

    fun setSubtitles(subtitles: Subtitles) {
        if (subtitles.equals(this.subtitles)) {
            return
        }
        this.subtitles = subtitles
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun getVisibleSubtitles(): Subtitles {
        val translation: String
        if (translationSubtitlesEnabled && !Objects.equals(language, "en")) {
            translation = subtitles.translation
        } else {
            translation = ""
        }
        when (practiceMode) {
            PracticeMode.LISTEN_SPEAK -> {
                return Subtitles(
                    subtitles.original,
                    translation,
                    subtitles.isInteractive,
                    subtitles.audioTrack,
                    subtitles.hiddenIndexes
                )
            }
            PracticeMode.HIDDEN_WORDS -> {
                if (subtitles.isInteractive || subtitlesEnabled) {
                    return Subtitles(
                        subtitles.original,
                        translation,
                        subtitles.isInteractive,
                        "",
                        subtitles.hiddenIndexes
                    )
                }
                return Subtitles(
                    "",
                    translation,
                    subtitles.isInteractive,
                    "",
                    subtitles.hiddenIndexes
                )
            }
            PracticeMode.READ_SPEAK -> {
                if (subtitles.isInteractive || subtitlesEnabled) {
                    return Subtitles(
                        subtitles.original,
                        translation,
                        subtitles.isInteractive,
                        "",
                        ArrayList()
                    )
                }
                return Subtitles(
                    "",
                    translation,
                    subtitles.isInteractive,
                    "",
                    ArrayList()
                )
            }
            else -> {
                return Subtitles(
                    "",
                    translation,
                    subtitles.isInteractive,
                    "",
                    ArrayList()
                )
            }
        }
    }

    fun setActorSubtitlesEnabledSetting(enabled: Boolean) {
        subtitlesEnabled = enabled
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun setTranslationSubtitlesEnabledSetting(enabled: Boolean) {
        translationSubtitlesEnabled = enabled
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun isSubtitlesEnabled(): Boolean {
        return subtitlesEnabled
    }

    fun isTranslationSubtitlesEnabled(): Boolean {
        return translationSubtitlesEnabled
    }

    fun setMode(practiceMode: PracticeMode) {
        this.practiceMode = practiceMode
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    class Subtitles(
        original: String,
        translation: String,
        isInteractive: Boolean,
        audioTrack: String,
        hiddenIndexes: List<WordIndex>
    ) {
        @JvmField
        var original: String = ""

        @JvmField
        var translation: String = ""

        @JvmField
        var audioTrack: String = ""

        @JvmField
        var isInteractive: Boolean = false

        @JvmField
        var hiddenIndexes: List<WordIndex>

        init {
            this.original = original
            this.translation = translation
            this.isInteractive = isInteractive
            this.audioTrack = audioTrack
            this.hiddenIndexes = hiddenIndexes
        }

        companion object {
            @JvmStatic
            fun empty(): Subtitles {
                return Subtitles("", "", false, "", ArrayList())
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }
            if (other == null || javaClass != other.javaClass) {
                return false
            }
            val subtitles = other as Subtitles
            return isInteractive == subtitles.isInteractive
                && original == subtitles.original
                && translation == subtitles.translation
        }
    }
}

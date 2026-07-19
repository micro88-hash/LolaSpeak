package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.regex.Pattern

class SubtitlesService(
    private val language: String,
    private val callback: Callback,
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
            .replace(",", "")
            .replace(".", "")
            .replace("!", "")
            .replace("\u2019", "'")
            .replace("?", "")
            .replace("(", "")
            .replace(")", "")
            .split(" ")
            .toTypedArray()
        val originalWords = subtitles.original
            .lowercase()
            .replace("\u2019", "'")
            .split(" ")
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
        if (subtitles == this.subtitles) return
        this.subtitles = subtitles
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }

    fun getVisibleSubtitles(): Subtitles {
        val translation = if (translationSubtitlesEnabled && language != UserLanguageHelper.ENG_LANG_CODE) {
            subtitles.translation
        } else {
            ""
        }
        return when (practiceMode) {
            PracticeMode.LISTEN_SPEAK -> Subtitles(
                subtitles.original,
                translation,
                subtitles.isInteractive,
                subtitles.audioTrack,
                subtitles.hiddenIndexes,
            )
            PracticeMode.HIDDEN_WORDS -> if (subtitles.isInteractive || subtitlesEnabled) {
                Subtitles(
                    subtitles.original,
                    translation,
                    subtitles.isInteractive,
                    "",
                    subtitles.hiddenIndexes,
                )
            } else {
                Subtitles(
                    "",
                    translation,
                    subtitles.isInteractive,
                    "",
                    subtitles.hiddenIndexes,
                )
            }
            PracticeMode.READ_SPEAK -> if (subtitles.isInteractive || subtitlesEnabled) {
                Subtitles(
                    subtitles.original,
                    translation,
                    subtitles.isInteractive,
                    "",
                    ArrayList(),
                )
            } else {
                Subtitles(
                    "",
                    translation,
                    subtitles.isInteractive,
                    "",
                    ArrayList(),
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

    fun isSubtitlesEnabled(): Boolean = subtitlesEnabled

    fun isTranslationSubtitlesEnabled(): Boolean = translationSubtitlesEnabled

    fun setMode(practiceMode: PracticeMode) {
        this.practiceMode = practiceMode
        callback.onVisibleSubtitlesUpdate(getVisibleSubtitles())
    }


    data class Subtitles(
        val original: String = "",
        val translation: String = "",
        val isInteractive: Boolean = false,
        val audioTrack: String = "",
        val hiddenIndexes: List<WordIndex> = emptyList(),
    ) {
        companion object {
            fun empty(): Subtitles = Subtitles()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true

            val subtitles = other as? Subtitles ?: return false
            return isInteractive == subtitles.isInteractive
                    && original == subtitles.original
                    && translation == subtitles.translation
        }

        override fun hashCode(): Int {
            var result = isInteractive.hashCode()
            result = 31 * result + original.hashCode()
            result = 31 * result + translation.hashCode()
            result = 31 * result + audioTrack.hashCode()
            result = 31 * result + hiddenIndexes.hashCode()
            return result
        }
    }
}

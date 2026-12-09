package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import java.util.Locale
import java.util.regex.Pattern
import kotlin.text.Regex
import kotlinx.parcelize.Parcelize

@Parcelize
data class SegmentData(
    val id: Int,
    @SerializedName("start_time")
    val startTime: Int,
    @SerializedName("end_time")
    val endTime: Int,
    val recognition: Boolean,
    val position: Int,
    @SerializedName("subtitles_source")
    val subtitlesSource: String,
    @SerializedName("subtitles_audio")
    val subtitlesAudio: String? = "",
    @SerializedName("wizard_id")
    val wizardID: String? = "",
    @SerializedName("hidden_words")
    val hiddenWords: List<String>?,
    @SerializedName("listen_and_speak")
    val listenAndSpeak: List<String>?,
    @SerializedName("subtitles_target")
    val subtitlesTarget: String,
    val pronunciation: SegmentPronunciationData?,
    @SerializedName("aligned_text")
    var alignedText: List<AlignedTextItem>? = emptyList()
) : Parcelable {

    val listenAndSpeakString: String
        get() = listenAndSpeak?.joinToString(",").orEmpty()

    val hiddenWordsString: String
        get() = hiddenWords?.joinToString(",").orEmpty()

    fun getHiddenWordsIndexes(mode: PracticeMode): List<WordIndex>? {
        val words = when (mode) {
            PracticeMode.LISTEN_SPEAK -> listenAndSpeak
            else -> hiddenWords
        } ?: return null

        val lowerCase = subtitlesSource.lowercase(Locale.getDefault())
        val splitWords = Regex(" ")
            .split(Regex("'").replace(lowerCase, "'"))
            .dropLastWhile { it.isEmpty() }
            .toTypedArray()

        val result = ArrayList<WordIndex>()
        for (word in words) {
            val trimmed = word.trim()
            val pattern = Pattern.compile("(\\W|^)(${Regex.escape(trimmed)})(\\W|$)")
            var offset = 0
            for (index in splitWords.indices) {
                if (pattern.matcher(splitWords[index]).matches()) {
                    val end = splitWords[index].length + offset
                    if (subtitlesSource.length > end) {
                        result.add(WordIndex(offset, end + 1))
                    } else if (subtitlesSource.length == end) {
                        result.add(WordIndex(offset, end))
                    }
                }
                offset += if (index == 0) {
                    splitWords[index].length
                } else {
                    splitWords[index].length + 1
                }
            }
        }
        return result
    }
}

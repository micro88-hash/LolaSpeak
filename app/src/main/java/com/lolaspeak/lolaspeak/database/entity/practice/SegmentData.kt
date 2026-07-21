package com.lolaspeak.lolaspeak.database.entity.practice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.database.entity.common.AlignedTextItem
import java.util.Locale
import java.util.regex.Pattern
import kotlin.text.Regex

data class SegmentData(
    val id: Int,
    @ColumnInfo("start_time")
    val startTime: Int,
    @ColumnInfo("end_time")
    val endTime: Int,
    val recognition: Boolean,
    val position: Int,
    @ColumnInfo("subtitles_source")
    val subtitlesSource: String,
    @ColumnInfo("subtitles_audio")
    val subtitlesAudio: String?,
    @ColumnInfo("wizard_id")
    val wizardID: String?,
    @ColumnInfo("hidden_words")
    val hiddenWords: List<String>?,
    @ColumnInfo("listen_and_speak")
    val listenAndSpeak: List<String>?,
    @ColumnInfo("subtitles_target")
    val subtitlesTarget: String,
    val pronunciation: SegmentPronunciationData,
    @ColumnInfo("aligned_text")
    var alignedText: List<AlignedTextItem>? = emptyList()
) {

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

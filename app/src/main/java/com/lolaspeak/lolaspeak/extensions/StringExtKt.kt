package com.lolaspeak.lolaspeak.extensions

import androidx.core.text.TextDirectionHeuristicsCompat
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.Locale
import java.util.regex.Pattern
import kotlin.math.min

fun String.bestLevenshteinScore(list: List<String>): Pair<Int, Int> {
    var result = Pair(-1, -1)
    list.forEachIndexed { index, item ->
        val distance = levenshteinDist(item)
        if (result.first == -1 || distance < result.second) {
            result = Pair(index, distance)
        }
    }
    return result
}

fun String.levenshteinDist(str: String): Int {
    val length = this.length
    val length2 = str.length
    if (length == 0) {
        return length2
    }
    var previous = IntArray(length) { it }
    var current = IntArray(length)
    var column = 1
    while (column < length2) {
        current[0] = column
        for (row in 1 until length) {
            val previousRow = row - 1
            current[row] = min(
                min(previous[row] + 1, current[previousRow] + 1),
                previous[previousRow] + if (this[previousRow] == str[column - 1]) 0 else 1,
            )
        }
        column++
        val swap = previous
        previous = current
        current = swap
    }
    return previous[length - 1]
}

fun String.getRecognizedWordsIndices(
    recognizedText: String,
    recognitionWords: Map<String, List<String>> = emptyMap(),
): List<WordIndex> {
    val result = ArrayList<WordIndex>()
    val recognizedWords = Regex(" ")
        .split(recognizedText.lowercase(Locale.getDefault()), 0)
        .dropLastWhile { it.isEmpty() }
        .toTypedArray()
    val sourceWords = Regex(" ")
        .split(Regex("\u2019").replace(lowercase(Locale.getDefault()), "'"), 0)
        .dropLastWhile { it.isEmpty() }
        .toTypedArray()
    val usedSourceIndices = ArrayList<Int>()

    for (recognizedWord in recognizedWords) {
        val pattern = Pattern.compile("(\\W|^)($recognizedWord)(\\W|$)")
        var matched = false
        var charOffset = 0

        for (sourceIndex in sourceWords.indices) {
            if (!matched && sourceIndex !in usedSourceIndices) {
                val cleanedWord = sourceWords[sourceIndex].replace(Regex("[.,:;?!]"), "")
                val directMatch = pattern.matcher(cleanedWord).matches()
                val synonymMatch = !directMatch &&
                        recognitionWords[cleanedWord]?.any { pattern.matcher(it).matches() } == true

                if (directMatch || synonymMatch) {
                    val sourceWord = sourceWords[sourceIndex]
                    when {
                        length > sourceWord.length + charOffset -> {
                            result += WordIndex(charOffset, sourceWord.length + charOffset + 1)
                            usedSourceIndices += sourceIndex
                            matched = true
                        }
                        length == sourceWord.length + charOffset -> {
                            result += WordIndex(charOffset, sourceWord.length + charOffset)
                            usedSourceIndices += sourceIndex
                            matched = true
                        }
                    }
                }
            }
            charOffset += if (sourceIndex == 0) {
                sourceWords[sourceIndex].length
            } else {
                sourceWords[sourceIndex].length + 1
            }
        }
    }
    return result
}

val String.cleaned: String
    get() = replace("ˈ", "")
        .replace("ˌ", "")
        .replace("(", "")
        .replace(")", "")
        .replace(Regex("\\s{2,}"), " ")
        .trim()

fun String.getWordIndices(): List<WordIndex> =
    Regex("\\b\\S+\\b").findAll(this).map { match ->
        WordIndex(match.range.first, match.range.last + 1)
    }.toList()

val String.noPunctuation: String
    get() = Regex("[\\p{Punct}&&[^']]").replace(this, "")

val String.noLeadingArticles: String
    get() = Regex("^\\s*(a|an|the|to)\\s+", RegexOption.IGNORE_CASE).replaceFirst(this, "")

val String.capitalizeFirstLetter: String
    get() {
        if (isEmpty()) {
            return this
        }
        val firstChar = this[0]
        return buildString {
            append(if (firstChar.isLowerCase()) firstChar.titlecaseChar() else firstChar)
            append(this@capitalizeFirstLetter.substring(1))
        }
    }

val String.wordsCount: Int
    get() = Regex("\\s+")
        .split(trim())
        .count { it.isNotEmpty() }

val String.splitInTwoLines: String
    get() {
        val midpoint = length / 2
        val lastSpaceBeforeMid = lastIndexOf(' ', midpoint)
        val firstSpaceAfterMid = indexOf(' ', midpoint)
        if (lastSpaceBeforeMid == -1 && firstSpaceAfterMid == -1) {
            return this
        }
        if (lastSpaceBeforeMid == -1) {
            return "${substring(0, firstSpaceAfterMid)}\n${substring(firstSpaceAfterMid + 1)}"
        }
        if (firstSpaceAfterMid == -1) {
            return "${substring(0, lastSpaceBeforeMid)}\n${substring(lastSpaceBeforeMid + 1)}"
        }
        return if (midpoint - lastSpaceBeforeMid < firstSpaceAfterMid - midpoint) {
            "${substring(0, lastSpaceBeforeMid)}\n${substring(lastSpaceBeforeMid + 1)}"
        } else {
            "${substring(0, firstSpaceAfterMid)}\n${substring(firstSpaceAfterMid + 1)}"
        }
    }

val String.isRtlText: Boolean
    get() = TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL.isRtl(this, 0, length)

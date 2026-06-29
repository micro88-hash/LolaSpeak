package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName
import java.util.List
class WordsOffset {
    private var xi: ,
    private val id: Int
    private val isCompleted: Boolean
    private val isCurrent: Boolean
    private val learned: Int
    private val lowerOffset: Int
    private val title: String
    private val upperOffset: Integer
    private val words: List<String>
    private val wordsCount: Int
    fun WordsOffset(i: Int, title: String, i2: Int, num: Integer, str: String, z: Boolean, words: List<String>, i3: Int, i4: Int, z2: Boolean): public {
        id = i
        title = title
        lowerOffset = i2
        upperOffset = num
        englishLevel = str
        isCurrent = z
        words = words
        wordsCount = i3
        learned = i4
        isCompleted = z2
    }
    fun getId(): Int {
        return id
    }
    fun getTitle(): String {
        return title
    }
    fun getLowerOffset(): Int {
        return lowerOffset
    }
    fun getUpperOffset(): Integer {
        return upperOffset
    }
    fun getEnglishLevel(): String {
        return englishLevel
    }
    fun getIsCurrent(): Boolean {
        return isCurrent
    }
    fun getWords(): List<String> {
        return words
    }
    fun getWordsCount(): Int {
        return wordsCount
    }
    fun getLearned(): Int {
        return learned
    }
    fun getIsCompleted(): Boolean {
        return isCompleted
    }
    fun getAnalyticsDifficulty(): String {
        val i: Int = lowerOffset
        val num: Integer = upperOffset
        return i + " - " + (num != null ? num.intValue() : 0)
    }
}

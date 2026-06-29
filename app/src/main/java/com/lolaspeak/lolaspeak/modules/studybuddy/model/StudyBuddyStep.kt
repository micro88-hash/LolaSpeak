package com.lolaspeak.lolaspeak.modules.studybuddy.model

import com.facebook.login.LoginLogger
class StudyBuddyStep {
    private var xi: ,
    private var answerText: String
    private var hintViewed: Boolean
    private var isAnswered: Boolean
    private var isCorrect: Boolean
    private val progress: Int
    private var repeatAfterError: Int
    private var skipped: Boolean
    fun getIsCorrect(): Boolean {
        return isCorrect
    }
    fun setCorrect(z: Boolean): Unit {
        isCorrect = z
    }
    fun getIsAnswered(): Boolean {
        return isAnswered
    }
    fun setAnswered(z: Boolean): Unit {
        isAnswered = z
    }
    fun getAnswerText(): String {
        return answerText
    }
    fun setAnswerText(str: String): Unit {
        answerText = str
    }
    fun getAnswerId(): Int {
        return answerId
    }
    fun setAnswerId(i: Int): Unit {
        answerId = i
    }
    fun getSkipped(): Boolean {
        return skipped
    }
    fun setSkipped(z: Boolean): Unit {
        skipped = z
    }
    fun reset(): Unit {
        repeatAfterError = 0
        hintViewed = false
        isCorrect = false
        isAnswered = false
        answerText = ""
        answerId = 0
        skipped = false
    }
}

package com.lolaspeak.lolaspeak.modules.studybuddy.model

data class StudyBuddyWordResult(
    val originalWordId: Int,
    val numberOfAttempts: Int,
    val hintViewed: Boolean,
    val isCorrect: Boolean,
    val answerText: String,
    val answerId: Int
)

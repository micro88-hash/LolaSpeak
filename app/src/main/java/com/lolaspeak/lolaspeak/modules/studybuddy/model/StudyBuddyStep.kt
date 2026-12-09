package com.lolaspeak.lolaspeak.modules.studybuddy.model

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhrase
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord

sealed class StudyBuddyStep(val progress: Int) {
    var repeatAfterError: Int = 0
    var hintViewed: Boolean = false
    var isCorrect: Boolean = false
    var isAnswered: Boolean = false
    var answerText: String = ""
    var answerId: Int = 0
    var skipped: Boolean = false

    fun reset() {
        repeatAfterError = 0
        hintViewed = false
        isCorrect = false
        isAnswered = false
        answerText = ""
        answerId = 0
        skipped = false
    }
}

class StudyBuddyMessageStep(
    val text: String,
    val audio: String,
    progress: Int
) : StudyBuddyStep(progress)

class StudyBuddyWordStep(
    val word: StudyBuddyWord,
    val favoritesAvailable: Boolean,
    progress: Int
) : StudyBuddyStep(progress)

class StudyBuddyPhraseStep(
    val phrase: StudyBuddyPhrase,
    progress: Int
) : StudyBuddyStep(progress)

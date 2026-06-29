package com.lolaspeak.lolaspeak.modules.studybuddy.model

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhrase
class StudyBuddyPhraseStep : StudyBuddyStep {
    private var xi: ,
    fun StudyBuddyPhraseStep(phrase: StudyBuddyPhrase, i: Int): public {
        super(i, null)
        phrase = phrase
    }
    fun getPhrase(): StudyBuddyPhrase {
        return phrase
    }
}

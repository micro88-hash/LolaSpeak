package com.lolaspeak.lolaspeak.modules.studybuddy.model

import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord
class StudyBuddyWordStep : StudyBuddyStep {
    private var xi: ,
    private val word: StudyBuddyWord
    fun StudyBuddyWordStep(word: StudyBuddyWord, z: Boolean, i: Int): public {
        super(i, null)
        word = word
        favoritesAvailable = z
    }
    fun getFavoritesAvailable(): Boolean {
        return favoritesAvailable
    }
    fun getWord(): StudyBuddyWord {
        return word
    }
}

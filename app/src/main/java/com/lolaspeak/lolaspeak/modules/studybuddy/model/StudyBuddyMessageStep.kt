package com.lolaspeak.lolaspeak.modules.studybuddy.model

import androidx.media3.common.MimeTypes
class StudyBuddyMessageStep : StudyBuddyStep {
    private var xi: ,
    private val text: String
    fun StudyBuddyMessageStep(text: String, audio: String, i: Int): public {
        super(i, null)
        text = text
        audio = audio
    }
    fun getAudio(): String {
        return audio
    }
    fun getText(): String {
        return text
    }
}

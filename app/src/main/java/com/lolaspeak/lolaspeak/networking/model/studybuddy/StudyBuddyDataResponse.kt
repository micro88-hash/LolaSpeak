package com.lolaspeak.lolaspeak.networking.model.studybuddy

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class StudyBuddyDataResponse(
    val phrases: List<StudyBuddyPhrase>,
    val words: List<StudyBuddyWord>
)

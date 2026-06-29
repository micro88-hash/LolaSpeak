package com.lolaspeak.lolaspeak.networking.model.studybuddy

import androidx.media3.common.MimeTypes
import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class StudyBuddyPhrase(
    val audio: String,
    val id: Int,
    val localized: StudyBuddyLocalized,
    val text: String,
    val words: List<Integer>
)

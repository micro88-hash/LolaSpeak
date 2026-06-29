package com.lolaspeak.lolaspeak.modules.studybuddyreward.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class StudyBuddyResultItem(
    val isCorrect: Boolean,
    val text: String
) : Parcelable

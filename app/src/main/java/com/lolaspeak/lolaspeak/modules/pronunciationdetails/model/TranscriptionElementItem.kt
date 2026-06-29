package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model

import androidx.media3.common.MimeTypes
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import java.util.Collection
import java.util.List
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class TranscriptionElementItem {
    INSTANCE(null),
    CORRECT("CORRECT", 0),
    ERROR("ERROR", 1),
    INCORRECT("INCORRECT", 2),
    NONE("NONE", 3)

}

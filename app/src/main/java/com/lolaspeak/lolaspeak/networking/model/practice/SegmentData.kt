package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import java.util.ArrayList
import java.util.ListIterator
import java.util.Locale
import java.util.regex.Pattern
import kotlin.text.Regex
@Parcelize
data class SegmentData(
    @SerializedName("end_time")
    val endTime: Int,
    @SerializedName("hidden_words")
    val hiddenWords: List<String>,
    val id: Int,
    @SerializedName("listen_and_speak")
    val listenAndSpeak: List<String>,
    val position: Int,
    val pronunciation: SegmentPronunciationData,
    val recognition: Boolean,
    @SerializedName("start_time")
    val startTime: Int,
    @SerializedName("subtitles_audio")
    val subtitlesAudio: String,
    @SerializedName("subtitles_source")
    val subtitlesSource: String,
    @SerializedName("subtitles_target")
    val subtitlesTarget: String,
    @SerializedName("wizard_id")
    val wizardID: String
) : Parcelable

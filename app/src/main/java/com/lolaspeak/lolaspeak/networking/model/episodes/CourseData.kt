package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.mixpanel.android.util.MPConstants
import java.util.List
data class CourseData(
    val background: String,
    @SerializedName("background_136_192")
    val background_136_192: String,
    val benefits: List<Benefit>,
    @SerializedName("course_cover_image_136_192")
    val courseCoverImage_136_192: String,
    @SerializedName("course_stats_advanced_vocabulary")
    val courseStatsAdvancedVocabulary: Int,
    @SerializedName("course_stats_idioms")
    val courseStatsIdioms: Int,
    @SerializedName("course_stats_phrasal_verbs")
    val courseStatsPhrasalVerbs: Int,
    @SerializedName("course_stats_slang")
    val courseStatsSlang: Int,
    @SerializedName("course_stats_total_words")
    val courseStatsTotalWords: Int,
    @SerializedName("course_title_image_190_80")
    val courseTitleImage_190_80: String,
    val description: String,
    @SerializedName("english_level")
    val englishLevel: String,
    val episodes: List<EpisodePreview>,
    @SerializedName("has_oscar")
    val hasOscar: Boolean,
    val id: Int,
    @SerializedName("next_episode_position")
    val nextEpisodePosition: Int,
    @SerializedName("overview_cover_image_375_280")
    val overviewCoverImage_375_280: String,
    @SerializedName("overview_title_image_280_120")
    val overviewTitleImage_280_120: String,
    @SerializedName("share_image")
    val shareImage: String,
    val title: String
)

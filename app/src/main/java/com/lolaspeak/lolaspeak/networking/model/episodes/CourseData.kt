package com.lolaspeak.lolaspeak.networking.model.episodes

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class CourseData(
    val id: Int,
    val title: String,
    val background: String?,
    @SerializedName("background_136_192")
    val background_136_192: String?,
    @SerializedName("course_cover_image_136_192")
    val courseCoverImage_136_192: String?,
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
    val courseTitleImage_190_80: String?,
    val description: String,
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("overview_cover_image_375_280")
    val overviewCoverImage_375_280: String?,
    @SerializedName("overview_title_image_280_120")
    val overviewTitleImage_280_120: String?,
    @SerializedName("has_oscar")
    val hasOscar: Boolean,
    val benefits: List<Benefit>,
    val episodes: List<EpisodePreview>,
    @SerializedName("next_episode_position")
    val nextEpisodePosition: Int,
    @SerializedName("share_image")
    val shareImage: String?
) : Parcelable

package com.lolaspeak.lolaspeak.database.entity.issues

import androidx.room.ColumnInfo

data class IssueRequestData(
    @ColumnInfo("kind_of_issue")
    val kindOfIssue: String,
    val message: String,
    @ColumnInfo("os_version")
    val osVersion: String,
    @ColumnInfo("app_version")
    val appVersion: String,
    @ColumnInfo("app_name")
    val appName: String,
    @ColumnInfo("device_model")
    val deviceModel: String,
    val contentId: Int? = null,
    @ColumnInfo("english_level")
    val englishLevel: String? = null,
    @ColumnInfo("extended_type")
    val extendedType: String? = null,
    @ColumnInfo("extended_content")
    val extendedContent: String? = null,
    @ColumnInfo("word_id")
    val wordId: Int? = null,
    @ColumnInfo("phrase_id")
    val phraseId: Int? = null,
    val platform: String = "ANDROID",
)

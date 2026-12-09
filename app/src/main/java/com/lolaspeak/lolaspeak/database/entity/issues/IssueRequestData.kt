package com.lolaspeak.lolaspeak.database.entity.issues


data class IssueRequestData(
    val kindOfIssue: String,
    val message: String,
    val osVersion: String,
    val appVersion: String,
    val appName: String,
    val deviceModel: String,
    val contentId: Int? = null,
    val englishLevel: String? = null,
    val extendedType: String? = null,
    val extendedContent: String? = null,
    val wordId: Int? = null,
    val phraseId: Int? = null,
    val platform: String = "ANDROID",
)

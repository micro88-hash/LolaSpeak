package com.lolaspeak.lolaspeak.modules.estimatedresults.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class EstimatedResultItem(
    val coverImage: Int,
    val learnToText: Int,
    val periodRes: Int,
    val periodValue: Int,
    val position: Int,
    val resultColor: String,
    val resultDescription: Int,
    val resultValue: Int
)

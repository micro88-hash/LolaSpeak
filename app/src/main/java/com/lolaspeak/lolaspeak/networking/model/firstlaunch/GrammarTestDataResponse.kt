package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import java.util.List
data class GrammarTestDataResponse(
    @SerializedName("grammar_test")
    val grammarTest: List<GrammarTestItem>
)

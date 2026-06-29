package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class ProgramSectionsScrollingParams(
    val isScrollingNeeded: Boolean,
    val scrollToItemIndex: Int,
    val scrollToSectionIndex: Int
)

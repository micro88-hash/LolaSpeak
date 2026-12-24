package com.lolaspeak.lolaspeak.modules.winbackoffer.activity

import android.os.Bundle
import com.lolaspeak.lolaspeak.components.LocalizedActivity

/** Offers are removed together with the plans page: the activity only closes again. */
class WinbackOfferActivity : LocalizedActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        overridePendingTransition(0, 0)
        finish()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val IS_FIRST_OFFER_EXTRA = "IS_FIRST_OFFER_EXTRA"
    }
}

package com.lolaspeak.lolaspeak.modules.freespeakingcategory

import android.app.Application
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractor
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object FreeSpeakingCategoryConfigurator {
    private var xi: ,
    private var freeSpeakingCategoryRouter: FreeSpeakingCategoryRouter
    private var freeSpeakingCategoryPresenter: FreeSpeakingCategoryPresenter
    private var application: Application
    private var application2: Application
    fun getCategoryId(activity: FreeSpeakingCategoryActivity): Int {
        return activity.getIntent().getIntExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, 0)
    }
    fun getCategoryName(activity: FreeSpeakingCategoryActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getCategoryImage(activity: FreeSpeakingCategoryActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getIsMyTopicsExtra(activity: FreeSpeakingCategoryActivity): Boolean {
        return activity.getIntent().getBooleanExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, false)
    }
}

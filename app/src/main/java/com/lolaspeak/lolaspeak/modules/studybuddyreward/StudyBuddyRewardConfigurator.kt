package com.lolaspeak.lolaspeak.modules.studybuddyreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractor
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenter
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
object StudyBuddyRewardConfigurator {
    private var xi: ,
    private var studyBuddyRewardRouter: StudyBuddyRewardRouter
    private var studyBuddyRewardPresenter: StudyBuddyRewardPresenter
    private var application: Application
    private var application2: Application
    fun getResultItems(activity: StudyBuddyRewardActivity): List<StudyBuddyResultItem> {
        val parcelableArrayListExtra: ArrayList = activity.getIntent().getParcelableArrayListExtra(StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA)
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : emptyList()
    }
}

package com.lolaspeak.lolaspeak.modules.recent.interactor

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityKind
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworkingInput
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData
import com.lolaspeak.lolaspeak.networking.model.recent.RecentItem
import com.lolaspeak.lolaspeak.networking.model.recent.RecentPeriod
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import java.util.ArrayList
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class RecentInteractor : RecentInteractorInput, CoroutineScope {
    private var xi: ,
    private var initializationJob: Job
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: RecentPresenterInput
    private val recentNetworking: RecentNetworkingInput
    fun getRecentActivityItems(recentData: RecentData): List<RecentActivityItem> {
        val arrayList: ArrayList = ArrayList()
        for (RecentPeriod recentPeriod : recentData.getData()) {
        arrayList.add(RecentActivityItem(0, null, 0, null, null, 0, null, true, RecentPeriodKind.INSTANCE.fromDbName(recentPeriod.getType()), false, 639, null))
        for (RecentItem recentItem : recentPeriod.getData()) {
        val recentActivityItem: RecentActivityItem = RecentActivityItem(recentItem.getItemId(), null, 0, RecentActivityKind.INSTANCE.fromDbName(recentItem.getKindOfRecent()), null, 0, null, false, null, recentItem.getAvailable(), TypedValues.PositionType.TYPE_DRAWPATH, null)
        val kind: RecentActivityKind = recentActivityItem.getKind()
        switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
        case 1:
        case 2:
        case 4:
        case 5:
        recentActivityItem.setName(recentItem.getTitle())
        recentActivityItem.setHeader(recentItem.getSecondaryTitle())
        recentActivityItem.setImageUrl(recentItem.getCover())
        break
        case 3:
        recentActivityItem.setName(recentItem.getTitle())
        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_journey_label)
        recentActivityItem.setImageUrl(recentItem.getCover())
        break
        case 6:
        recentActivityItem.setName(recentItem.getTitle())
        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_speak_label)
        recentActivityItem.setImageUrl(recentItem.getCover())
        break
        case 7:
        recentActivityItem.setName(recentItem.getTitle())
        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_journey_label)
        recentActivityItem.setImageUrl(recentItem.getCover())
        break
        arrayList.add(recentActivityItem)
        return arrayList
    }
    fun close(): Unit {
        presenter.close()
    }
}

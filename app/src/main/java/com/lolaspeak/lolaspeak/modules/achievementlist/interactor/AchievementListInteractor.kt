package com.lolaspeak.lolaspeak.modules.achievementlist.interactor

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
class AchievementListInteractor : AchievementListInteractorInput, CoroutineScope {
    private var xi: ,
    private val items: List<Parcelable>
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: AchievementListPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun AchievementListInteractor(presenter: AchievementListPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, localStorage: LocalStorageInput, items: List<Parcelable>): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        localStorage = localStorage
        items = items
    }
    fun initialize(): Unit {
        if (!items.isEmpty()) {
        val achievementListPresenterInput: AchievementListPresenterInput = presenter
        val list: List<Parcelable> = items
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (Parcelable parcelable : list) {
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem")
        arrayList.add((AchievementItem) parcelable)
        achievementListPresenterInput.presentAchievements(arrayList)
        val first: Any = first((List<? extends Object>) items)
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem")
        val achievementItem: AchievementItem = (AchievementItem) first
        if (achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST()
        return
        } else {
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(achievementItem.getKind())
        return
        close()
    }
    fun close(): Unit {
        presenter.close()
    }
    fun openAchievement(item: AchievementItem): Unit {
        if (item.getKind() == AchievementKind.LOSCAR_AWARDS) {
        presenter.presentCourse(item.getCourseId())
        } else if (item.getState() == AchievementState.COMPLETED) {
        presenter.presentAchievement(item)
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME_NESTED_LIST, item.getKind(), item.getLevel())
    }
}

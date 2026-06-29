package com.lolaspeak.lolaspeak.modules.halloffame.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.networking.model.progress.LoscarAwardItem
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.ArrayList
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class HallOfFameInteractor : HallOfFameInteractorInput, CoroutineScope {
    private var k: ,
    private var initializationJob: Job
    private var isInitialized: Boolean
    private var lordOfTimeItems: List<AchievementItem>
    private var loscarAwardsItems: List<AchievementItem>
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: HallOfFamePresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private var pronunciationGuruItems: List<AchievementItem>
    private var speakingMasterItems: List<AchievementItem>
    private var streakPowerItems: List<AchievementItem>
    fun getAchievementItems(kind: AchievementKind, achievements: List<Achievement>): List<AchievementItem> {
        val list: List<Achievement> = achievements
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val i: Int = 0
        for (Object obj : list) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val achievement: Achievement = (Achievement) obj
        val parse: AchievementState = AchievementState.INSTANCE.parse(achievement.getState())
        val image: String = achievement.getImage()
        val str: String = image == null ? "" : image
        val bigImage: String = achievement.getBigImage()
        val str2: String = bigImage == null ? "" : bigImage
        val shareImage: String = achievement.getShareImage()
        arrayList.add(AchievementItem(kind, parse, str, str2, shareImage == null ? "" : shareImage, achievement.getAmount(), 0, 0, achievement.getTotalAmount(), i2, 0, false, 3264, null))
        i = i2
        return arrayList
    }
    fun addSeeMoreItem(items: List<AchievementItem>): List<AchievementItem> {
        return toList(items)
    }
    fun getLoscarAwardsItems(loscarAwardItems: List<LoscarAwardItem>): List<AchievementItem> {
        val list: List<LoscarAwardItem> = loscarAwardItems
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        for (LoscarAwardItem loscarAwardItem : list) {
        val achievementKind: AchievementKind = AchievementKind.LOSCAR_AWARDS
        val courseId: Int = loscarAwardItem.getCourseId()
        val titleImage: String = loscarAwardItem.getTitleImage()
        if (titleImage == null) {
        titleImage = ""
        arrayList.add(AchievementItem(achievementKind, null, titleImage, null, null, loscarAwardItem.getCompletedEpisodesCount(), 0, 0, loscarAwardItem.getEpisodesCount(), 0, courseId, false, 2778, null))
        return arrayList
    }
    fun openAchievement(item: AchievementItem): Unit {
        if (item.getKind() == AchievementKind.LOSCAR_AWARDS) {
        presenter.presentCourse(item.getCourseId())
        } else if (item.getState() == AchievementState.COMPLETED) {
        presenter.presentAchievement(item, false)
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.getKind(), item.getLevel())
    }
    fun openAchievementList(kind: AchievementKind): Unit {
        List<AchievementItem> list
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
        case 1:
        list = loscarAwardsItems
        break
        case 2:
        list = lordOfTimeItems
        break
        case 3:
        list = pronunciationGuruItems
        break
        case 4:
        list = speakingMasterItems
        break
        case 5:
        list = streakPowerItems
        break
        case 6:
        return
        default:
        throw NoWhenBranchMatchedException()
        presenter.presentAchievementsList(list)
    }
    fun close(): Unit {
        presenter.close()
    }
}

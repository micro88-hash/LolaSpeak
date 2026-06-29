package com.lolaspeak.lolaspeak.modules.profile.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Comparator
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.comparisons.ComparisonsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class ProfileInteractor : ProfileInteractorInput, CoroutineScope {
    private var k: ,
    private var currentStreakCount: Int
    private var initializationJob: Job
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private var isInitialized: Boolean
    private var lastAvailableIconNumber: Int
    private var leaderboardButtonsData: LeaderboardButtonsData
    private val leaderboardNetworking: LeaderboardNetworkingInput
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val paywallService: PaywallServiceInput
    private val presenter: ProfilePresenterInput
    private val profileNetworking: ProfileNetworkingInput
    private val remoteConfigService: RemoteConfigServiceInput
    private val scrollToStreak: Boolean
    private val user: UserInput
    override suspend fun trackCurrentActivityTime(): Any {
        val j: Long = 1000
        val currentTimeMillis: Int = (int) ((System.currentTimeMillis() / j) - localStorage.getUserSessionStartTime())
        if (currentTimeMillis != 0) {
        localStorage.setUserSessionDuration(0)
        localStorage.setUserSessionStartTime(System.currentTimeMillis() / j)
        val increaseActivityTime: Any = profileNetworking.increaseActivityTime(ActivityTimeResponseData(currentTimeMillis), continuation)
        val increaseActivityTime: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? increaseActivityTime : Unit
        return Unit
    }
    fun checkNewAchievements(): Unit {
        launch(this, Dispatchers.getIO(), null, ProfileInteractor$checkNewAchievements$1(this, null), 2, null)
    }
    fun updateProfileUI(progressData: ProgressData, isSubscribed: Boolean): Unit {
        presenter.presentLeaderboardButtons(leaderboardButtonsData)
        presenter.presentLoginButtons(isAnonymousUser())
        presenter.presentUserStreak(progressData.getCurrentStreaksCount(), progressData.getNumberOfFreezes(), progressData.getStreaks(), progressData.getChallengeStreaksDays(), progressData.getChallengeStreaksProgress())
        presenter.presentActivityTime(progressData.getActivityTime())
        presenter.presentWordsSpoken(progressData.getTotalWords())
        if (AppIconSelectorHelper.INSTANCE.getAvailableIcons(lastAvailableIconNumber).isEmpty()) {
        presenter.presentUserStreakIconButtonHide()
        } else {
        requestCurrentIconUpdate()
        if (!isInitialized) {
        val achievements: AchievementsData = progressData.getAchievements()
        presenter.presentHallOfFameCarousel(sortedWith(plus((Collection) plus((Collection) plus((Collection) getAchievementItems(AchievementKind.LORD_OF_TIME, achievements.getLordOfTime()), (Iterable) getAchievementItems(AchievementKind.PRONUNCIATION_GURU, achievements.getPronunciationGuru())), (Iterable) getAchievementItems(AchievementKind.SPEAKING_MASTER, achievements.getSpeakingMaster())), (Iterable) getAchievementItems(AchievementKind.STREAKS_POWER, achievements.getStreakPower())), Comparator() {                 /* JADX WARN: Multi-variable type inference failed */
        override // java.util.Comparator
        int compare(T t, T t2) {
        int i
        val i2: Int = ProfileInteractor.WhenMappings.$EnumSwitchMapping$0[((AchievementItem) t).getState().ordinal()]
        val i3: Int = 0
        if (i2 == 1) {
        i = 0
        } else if (i2 == 2) {
        i = 1
        } else {
        if (i2 != 3) {
        throw NoWhenBranchMatchedException()
        i = 2
        val valueOf: Integer = Integer.valueOf(i)
        val i4: Int = ProfileInteractor.WhenMappings.$EnumSwitchMapping$0[((AchievementItem) t2).getState().ordinal()]
        if (i4 != 1) {
        if (i4 == 2) {
        i3 = 1
        } else {
        if (i4 != 3) {
        throw NoWhenBranchMatchedException()
        i3 = 2
        return ComparisonsKt.compareValues(valueOf, Integer.valueOf(i3))
        }))
        presenter.presentYourSubscription(isSubscribed)
    }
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
    fun openSettings(): Unit {
        presenter.presentSettings()
    }
    fun requestShareStreak(): Unit {
        presenter.presentShareStreak(currentStreakCount)
    }
    fun requestChangeIcon(): Unit {
        presenter.presentIconChangeModal(lastAvailableIconNumber)
    }
    fun requestCurrentIconUpdate(): Unit {
        presenter.presentUserStreakIconButtonShow(AppIconSelectorHelper.INSTANCE.getIconData(localStorage.getCurrentIconId()).getIconResource())
    }
    fun requestClose(): Unit {
        presenter.presentClose()
    }
    fun requestLeaderboard(): Unit {
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.PROFILE)
        presenter.presentLeaderboard()
    }
    fun requestCompetitionStart(): Unit {
        mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(LeaderboardSource.PROFILE)
        presenter.presentCompetitionStart()
    }
    fun requestLeaderboardUserEdit(): Unit {
        presenter.presentLeaderboardUserEdit(leaderboardButtonsData.getAvatar(), leaderboardButtonsData.getUsername())
    }
    fun requestAuthorization(email: String, packageName: String): Unit {
        Object obj
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
        presenter.presentLoginButtonEnabled(false)
        val it: Iterator<T> = remoteConfigService.getReviewAccounts().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        } else {
        obj = it.next()
        if (equals(((ReviewAccount) obj).getEmail(), trim((CharSequence) email).toString(), true)) {
        break
        val reviewAccount: ReviewAccount = (ReviewAccount) obj
        if (reviewAccount != null) {
        localStorage.setReviewAccountEmail(reviewAccount.getEmail())
        presenter.presentMainActivity(false)
        } else {
        user.sendSignInLink(email, packageName, UserInput.AuthorizationCallback() {                     override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void success() {
        LocalStorageInput localStorageInput
        ProfilePresenterInput profilePresenterInput
        ProfilePresenterInput profilePresenterInput2
        localStorageInput = ProfileInteractor.localStorage
        localStorageInput.setEmailLinkAuthorization(email)
        profilePresenterInput = ProfileInteractor.presenter
        profilePresenterInput.presentLoginButtonEnabled(true)
        profilePresenterInput2 = ProfileInteractor.presenter
        profilePresenterInput2.presentSuccessEmailSent(email)
        launch(ProfileInteractor.this, Dispatchers.getIO(), null, ProfileInteractor$requestAuthorization$1$success$1(ProfileInteractor.this, email, null), 2, null)
        override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void failure(Exception e) {
        ProfilePresenterInput profilePresenterInput
        profilePresenterInput = ProfileInteractor.presenter
        profilePresenterInput.presentLoginButtonEnabled(true)
        })
    }
    fun requestHallOfFame(): Unit {
        presenter.presentHallOfFame()
    }
    fun requestAchievement(item: AchievementItem): Unit {
        if (item.getState() == AchievementState.COMPLETED) {
        presenter.presentAchievement(item, false)
        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.getKind(), item.getLevel())
    }
    fun requestYoutube(): Unit {
        presenter.presentYoutube()
    }
    fun requestTiktok(): Unit {
        presenter.presentTiktok()
    }
    fun requestFacebook(): Unit {
        presenter.presentFacebook()
    }
    fun requestInstagram(): Unit {
        presenter.presentInstagram()
    }
    fun requestPaywall(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
}

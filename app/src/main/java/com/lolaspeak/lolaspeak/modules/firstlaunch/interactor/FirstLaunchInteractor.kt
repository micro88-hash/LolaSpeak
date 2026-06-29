package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor

import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.OnboardingReview
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Struggle
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysItem
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import io.sentry.protocol.User
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.LinkedHashSet
import java.util.List
import java.util.Set
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.random.Random
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class FirstLaunchInteractor : FirstLaunchInteractorInput, CoroutineScope {
    private var k: ,
    private var ageId: Int
    private var ageItems: List<Item>
    private var completedStrugglesCount: Int
    private var currentScreenIndex: Int
    private var englishLevel: EnglishLevel
    private val firstLaunchHelper: FirstLaunchHelper
    private var howDidYouFindId: Int
    private var howDidYouFindItems: List<Item>
    private var hows: List<HowsItem>
    private val internalAnalytics: InternalAnalyticsInput
    private val isNewFlow: Boolean
    private val localStorage: LocalStorageInput
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: FirstLaunchNetworkingInput
    private var notificationTime: DailyNotificationTime
    private val paywallService: PaywallServiceInput
    private var practiceGoal: PracticeGoal
    private val presenter: FirstLaunchPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private var reviews: List<OnboardingReview>
    private var selectedHows: List<Integer>
    private var selectedStruggles: List<Integer>
    private var selectedTopics: List<Integer>
    private var selectedWhys: List<Integer>
    private var skippableSteps: Set<FirstLaunchPageType>
    private var skippableStepsAnswered: Set<FirstLaunchPageType>
    private val startTimeMillis: Long
    private var struggles: List<Struggle>
    private var topics: List<Topic>
    private val user: UserInput
    private var username: String
    private var whys: List<WhysItem>
    fun getFirstLaunchPages(): List<FirstLaunchPageItem> {
        FirstLaunchPageItem firstLaunchPageItem
        val screensScenario: List<FirstLaunchPageType> = firstLaunchHelper.getScreensScenario()
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(screensScenario, 10))
        for (FirstLaunchPageType firstLaunchPageType : screensScenario) {
        switch (WhenMappings.$EnumSwitchMapping$0[firstLaunchPageType.ordinal()]) {
        case 1:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getHowDidYouFindItems(howDidYouFindItems, howDidYouFindId), true, false, null, 16, null)
        break
        case 2:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, false, null, 16, null)
        break
        case 3:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getAgeItems(ageItems, ageId), true, false, null, 16, null)
        break
        case 4:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, false, null, 16, null)
        break
        case 5:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getLevelsItems(englishLevel), true, false, null, 16, null)
        break
        case 6:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getHowsItems(hows, selectedHows), true, true, null, 16, null)
        break
        case 7:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getWhysItems(whys, selectedWhys), true, true, null, 16, null)
        break
        case 8:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, true, null, 16, null)
        break
        case 9:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getStruggleItems(struggles, selectedStruggles), true, true, null, 16, null)
        break
        case 10:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, false, null, 16, null)
        break
        case 11:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getTopicItems(topics, selectedTopics), false, true, null, 16, null)
        break
        case 12:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, true, null, 16, null)
        break
        case 13:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getPracticeGoalsItems(practiceGoal), true, false, null, 16, null)
        break
        case 14:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, false, null, 16, null)
        break
        case 15:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, emptyList(), false, false, null, 16, null)
        break
        case 16:
        firstLaunchPageItem = FirstLaunchPageItem(firstLaunchPageType, firstLaunchHelper.getReviewItems(reviews), false, true, null, 16, null)
        break
        default:
        throw NoWhenBranchMatchedException()
        arrayList.add(firstLaunchPageItem)
        return arrayList
    }
    fun requestSkipToNextStep(): Unit {
        if (((FirstLaunchPageType) getOrNull(firstLaunchHelper.getScreensScenario(), currentScreenIndex)) == FirstLaunchPageType.NAME) {
        username = ""
        requestNextStep()
    }
    fun requestNextStep(): Unit {
        Object obj
        val firstLaunchPageType: FirstLaunchPageType = (FirstLaunchPageType) getOrNull(firstLaunchHelper.getScreensScenario(), currentScreenIndex)
        if (firstLaunchPageType == null || firstLaunchPageType == lastOrNull((List) firstLaunchHelper.getScreensScenario())) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$1(this, null), 2, null)
        val size: Int = skippableSteps.size() + 1
        val size2: Int = skippableStepsAnswered.size()
        if (localStorage.getOnboardingVideoCompleted()) {
        size2++
        val f: Float = size2 / size
        val it: Iterator<T> = ageItems.iterator()
        while (true) {
        if (it.hasNext()) {
        obj = it.next()
        if (((HowDidYouFindAndAgeResponse.Item) obj).getId() == ageId) {
        break
        } else {
        obj = null
        break
        val item: Item = (HowDidYouFindAndAgeResponse.Item) obj
        val title: String = item != null ? item.getTitle() : null
        val i: Int = howDidYouFindId
        presenter.presentEstimatedResults(practiceGoal, f, title, i != -1 ? Integer.valueOf(i) : null, englishLevel.name())
        return
        if (firstLaunchPageType == FirstLaunchPageType.HOW_DID_YOU_FIND) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$2(this, firstLaunchPageType, null), 2, null)
        if (firstLaunchPageType == FirstLaunchPageType.NAME) {
        skippableSteps.add(firstLaunchPageType)
        skippableStepsAnswered.remove(firstLaunchPageType)
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$3(this, null), 2, null)
        if (username.length() == 0) {
        mixpanelAnalytics.FIRST_LAUNCH_SKIP()
        } else {
        skippableStepsAnswered.add(firstLaunchPageType)
        mixpanelAnalytics.FIRST_LAUNCH_NAME_SENT()
        if (firstLaunchPageType == FirstLaunchPageType.AGE) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$4(this, firstLaunchPageType, null), 2, null)
        if (firstLaunchPageType == FirstLaunchPageType.ENGLISH_LEVEL) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$5(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_LEVEL_SELECTED(englishLevel.toString())
        if (firstLaunchPageType == FirstLaunchPageType.HOWS) {
        skippableSteps.add(firstLaunchPageType)
        skippableStepsAnswered.remove(firstLaunchPageType)
        if (!selectedHows.isEmpty()) {
        skippableStepsAnswered.add(firstLaunchPageType)
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$6(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(selectedHows)
        if (firstLaunchPageType == FirstLaunchPageType.WHYS) {
        skippableSteps.add(firstLaunchPageType)
        skippableStepsAnswered.remove(firstLaunchPageType)
        if (!selectedWhys.isEmpty()) {
        skippableStepsAnswered.add(firstLaunchPageType)
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$7(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_REASON_OPTIONS_SELECTED(selectedWhys)
        if (firstLaunchPageType == FirstLaunchPageType.STRUGGLES) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$8(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(selectedStruggles)
        val list: List<Struggle> = struggles
        val arrayList: ArrayList = ArrayList()
        for (Object obj2 : list) {
        if (selectedStruggles.contains(Integer.valueOf(((Struggle) obj2).getId()))) {
        arrayList.add(obj2)
        val arrayList2: ArrayList = arrayList
        val arrayList3: ArrayList = ArrayList(collectionSizeOrDefault(arrayList2, 10))
        val it2: Iterator = arrayList2.iterator()
        while (it2.hasNext()) {
        arrayList3.add(((Struggle) it2.next()).getWatchVideo())
        presenter.presentTips(arrayList3)
        return
        if (firstLaunchPageType == FirstLaunchPageType.LANGUAGE_TEST) {
        skippableSteps.add(firstLaunchPageType)
        skippableStepsAnswered.remove(firstLaunchPageType)
        presenter.presentLanguageTest(!isNewFlow)
        return
        if (firstLaunchPageType == FirstLaunchPageType.FAVORITE_TOPIC) {
        skippableSteps.add(firstLaunchPageType)
        skippableStepsAnswered.remove(firstLaunchPageType)
        if (!selectedTopics.isEmpty()) {
        skippableStepsAnswered.add(firstLaunchPageType)
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$9(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_TOPICS_SELECTED(selectedTopics)
        if (firstLaunchPageType == FirstLaunchPageType.PRACTICE_GOAL) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$requestNextStep$10(this, null), 2, null)
        mixpanelAnalytics.FIRST_LAUNCH_GOAL_SELECTED(practiceGoal.toString())
        if (firstLaunchPageType == FirstLaunchPageType.NOTIFICATION_TIME) {
        val dailyNotificationTime: DailyNotificationTime = notificationTime
        if (dailyNotificationTime == null) {
        return
        localStorage.setDailyNotificationTime(dailyNotificationTime)
        presenter.requestNotificationPermission()
        mixpanelAnalytics.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(dailyNotificationTime.toString())
        return
        moveToNextStep()
    }
    fun moveToNextStep(): Unit {
        currentScreenIndex++
        notifyScreenChanged()
    }
    fun prevStep(): Unit {
        val firstLaunchPageType: FirstLaunchPageType = (FirstLaunchPageType) getOrNull(firstLaunchHelper.getScreensScenario(), currentScreenIndex)
        if (firstLaunchPageType == firstOrNull((List) firstLaunchHelper.getScreensScenario()) || firstLaunchPageType == lastOrNull((List) firstLaunchHelper.getScreensScenario())) {
        return
        currentScreenIndex--
        notifyScreenChanged()
    }
    fun onPageSelected(position: Int): Unit {
        int i
        val firstLaunchPageType: FirstLaunchPageType = (FirstLaunchPageType) getOrNull(firstLaunchHelper.getScreensScenario(), position)
        val i2: Int = 0
        presenter.presentContinueButtonAsStart(false)
        presenter.presentContinueButtonEnabled(true)
        presenter.presentSkipButtonVisible(false)
        presenter.presentBackButtonVisible((firstLaunchPageType == firstOrNull((List) firstLaunchHelper.getScreensScenario()) || firstLaunchPageType == lastOrNull((List) firstLaunchHelper.getScreensScenario())) ? false : true)
        val it: Iterator<FirstLaunchPageType> = firstLaunchHelper.getScreensScenario().iterator()
        val i3: Int = 0
        while (true) {
        i = -1
        if (!it.hasNext()) {
        i3 = -1
        break
        } else if (it.next() == FirstLaunchPageType.WELCOME_ABOARD) {
        break
        } else {
        i3++
        presenter.presentWelcomeVideoPause(i3)
        val it2: Iterator<FirstLaunchPageType> = firstLaunchHelper.getScreensScenario().iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        if (it2.next() == FirstLaunchPageType.GOOD_HANDS) {
        i = i2
        break
        i2++
        presenter.presentGoodHandsVideoPause(i)
        if (firstLaunchPageType != null) {
        val i4: Int = WhenMappings.$EnumSwitchMapping$0[firstLaunchPageType.ordinal()]
        if (i4 == 1) {
        presenter.presentHowDidYouFindStep()
        return
        if (i4 == 2) {
        presenter.presentSkipButtonVisible(true)
        presenter.presentNameStep(position)
        return
        if (i4 == 4) {
        presenter.presentWelcomeVideoPlay(position)
        presenter.presentWelcomeAboardHeader(position, username)
        return
        if (i4 == 12) {
        presenter.presentGoodCompanyStep(position)
        return
        if (i4 != 15) {
        if (i4 == 16) {
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$onPageSelected$1(this, null), 2, null)
        val list: List<Topic> = topics
        val arrayList: ArrayList = ArrayList()
        for (Object obj : list) {
        if (selectedTopics.contains(Integer.valueOf(((Topic) obj).getId()))) {
        arrayList.add(obj)
        val mutableList: List = toMutableList((Collection) arrayList)
        if (mutableList.size() < 3 && !topics.isEmpty()) {
        while (mutableList.size() < 3) {
        val topic: Topic = (Topic) random(topics, Random.INSTANCE)
        if (!mutableList.contains(topic)) {
        mutableList.add(topic)
        presenter.presentPersonalizingStep(currentScreenIndex, take(shuffled(mutableList), 3))
        mixpanelAnalytics.FIRST_LAUNCH_START_PERSONALIZATION()
        return
        switch (i4) {
        case 8:
        presenter.presentGoodHandsStep(position)
        break
        case 9:
        presenter.presentContinueButtonEnabled(!selectedStruggles.isEmpty())
        break
        case 10:
        presenter.presentContinueButtonAsStart(true)
        break
        return
        val list2: List<Struggle> = struggles
        val arrayList2: ArrayList = ArrayList()
        for (Object obj2 : list2) {
        if (selectedStruggles.contains(Integer.valueOf(((Struggle) obj2).getId()))) {
        arrayList2.add(obj2)
        val arrayList3: ArrayList = arrayList2
        val arrayList4: ArrayList = ArrayList(collectionSizeOrDefault(arrayList3, 10))
        val it3: Iterator = arrayList3.iterator()
        while (true) {
        val str: String = ""
        if (!it3.hasNext()) {
        break
        val struggle: Struggle = (Struggle) it3.next()
        val title: String = struggle.getTitle()
        val image: String = struggle.getImage()
        if (image != null) {
        str = image
        arrayList4.add(FirstLaunchSummaryListItem(title, str))
        val arrayList5: ArrayList = arrayList4
        val list3: List<WhysItem> = whys
        val arrayList6: ArrayList = ArrayList()
        for (Object obj3 : list3) {
        if (selectedWhys.contains(Integer.valueOf(((WhysItem) obj3).getId()))) {
        arrayList6.add(obj3)
        val arrayList7: ArrayList<WhysItem> = arrayList6
        val arrayList8: ArrayList = ArrayList(collectionSizeOrDefault(arrayList7, 10))
        for (WhysItem whysItem : arrayList7) {
        val title2: String = whysItem.getTitle()
        val image2: String = whysItem.getImage()
        if (image2 == null) {
        image2 = ""
        arrayList8.add(FirstLaunchSummaryListItem(title2, image2))
        val arrayList9: ArrayList = arrayList8
        val list4: List<Topic> = topics
        val arrayList10: ArrayList = ArrayList()
        for (Object obj4 : list4) {
        if (selectedTopics.contains(Integer.valueOf(((Topic) obj4).getId()))) {
        arrayList10.add(obj4)
        val arrayList11: ArrayList<Topic> = arrayList10
        val arrayList12: ArrayList = ArrayList(collectionSizeOrDefault(arrayList11, 10))
        for (Topic topic2 : arrayList11) {
        val title3: String = topic2.getTitle()
        val icon: String = topic2.getIcon()
        if (icon == null) {
        icon = ""
        arrayList12.add(FirstLaunchSummaryListItem(title3, icon))
        val arrayList13: ArrayList = arrayList12
        val list5: List<HowsItem> = hows
        val arrayList14: ArrayList = ArrayList()
        for (Object obj5 : list5) {
        if (selectedHows.contains(Integer.valueOf(((HowsItem) obj5).getId()))) {
        arrayList14.add(obj5)
        val arrayList15: ArrayList<HowsItem> = arrayList14
        val arrayList16: ArrayList = ArrayList(collectionSizeOrDefault(arrayList15, 10))
        for (HowsItem howsItem : arrayList15) {
        val title4: String = howsItem.getTitle()
        val image3: String = howsItem.getImage()
        if (image3 == null) {
        image3 = ""
        arrayList16.add(FirstLaunchSummaryListItem(title4, image3))
        val arrayList17: ArrayList = arrayList16
        val firstLaunchPresenterInput: FirstLaunchPresenterInput = presenter
        val str2: String = username
        val englishLevel: EnglishLevel = englishLevel
        val practiceGoal: PracticeGoal = practiceGoal
        val currentLanguage: String = localStorage.getCurrentLanguage()
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)")
        val currentLanguageName: String = localStorage.getCurrentLanguageName()
        Intrinsics.checkNotNullExpressionValue(currentLanguageName, "getCurrentLanguageName(...)")
        firstLaunchPresenterInput.presentSummaryStep(position, str2, englishLevel, practiceGoal, currentLanguage, currentLanguageName, arrayList5, arrayList9, arrayList13, arrayList17)
    }
    fun struggleTipsCompleted(completedStrugglesCount: Int): Unit {
        completedStrugglesCount = completedStrugglesCount
        moveToNextStep()
    }
    fun vocabularyTestCompleted(testCompleted: Boolean): Unit {
        if (testCompleted) {
        skippableStepsAnswered.add(FirstLaunchPageType.LANGUAGE_TEST)
        moveToNextStep()
    }
    fun notificationPermissionCompleted(granted: Boolean): Unit {
        localStorage.setNotificationIsEnabled(granted)
        launch(this, Dispatchers.getIO(), null, FirstLaunchInteractor$notificationPermissionCompleted$1(this, granted, null), 2, null)
        moveToNextStep()
    }
    fun onListItemsSelected(pageType: FirstLaunchPageType, selectedItems: List<FirstLaunchListItem>): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[pageType.ordinal()]
        if (i == 1) {
        val firstLaunchListItem: FirstLaunchListItem = (FirstLaunchListItem) firstOrNull((List) selectedItems)
        if (firstLaunchListItem != null) {
        howDidYouFindId = firstLaunchListItem.getId()
        return
        return
        if (i == 3) {
        val firstLaunchListItem2: FirstLaunchListItem = (FirstLaunchListItem) firstOrNull((List) selectedItems)
        if (firstLaunchListItem2 != null) {
        ageId = firstLaunchListItem2.getId()
        return
        return
        if (i == 9) {
        val list: List<FirstLaunchListItem> = selectedItems
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        arrayList.add(Integer.valueOf(((FirstLaunchListItem) it.next()).getId()))
        selectedStruggles = arrayList
        presenter.presentContinueButtonEnabled(!r5.isEmpty())
        return
        if (i == 11) {
        val list2: List<FirstLaunchListItem> = selectedItems
        val arrayList2: ArrayList = ArrayList(collectionSizeOrDefault(list2, 10))
        val it2: Iterator<T> = list2.iterator()
        while (it2.hasNext()) {
        arrayList2.add(Integer.valueOf(((FirstLaunchListItem) it2.next()).getId()))
        selectedTopics = arrayList2
        return
        val obj: Any = null
        if (i == 13) {
        val firstLaunchListItem3: FirstLaunchListItem = (FirstLaunchListItem) firstOrNull((List) selectedItems)
        if (firstLaunchListItem3 != null) {
        val it3: Iterator<E> = PracticeGoal.getEntries().iterator()
        while (true) {
        if (!it3.hasNext()) {
        break
        val next: Any = it3.next()
        if (Intrinsics.areEqual(((PracticeGoal) next).name(), firstLaunchListItem3.getValue())) {
        obj = next
        break
        val practiceGoal: PracticeGoal = (PracticeGoal) obj
        if (practiceGoal == null) {
        practiceGoal = practiceGoal
        practiceGoal = practiceGoal
        return
        return
        if (i == 5) {
        val firstLaunchListItem4: FirstLaunchListItem = (FirstLaunchListItem) firstOrNull((List) selectedItems)
        if (firstLaunchListItem4 != null) {
        val it4: Iterator<E> = EnglishLevel.getEntries().iterator()
        while (true) {
        if (!it4.hasNext()) {
        break
        val next2: Any = it4.next()
        if (Intrinsics.areEqual(((EnglishLevel) next2).name(), firstLaunchListItem4.getValue())) {
        obj = next2
        break
        val englishLevel: EnglishLevel = (EnglishLevel) obj
        if (englishLevel == null) {
        englishLevel = englishLevel
        englishLevel = englishLevel
        return
        return
        if (i == 6) {
        val list3: List<FirstLaunchListItem> = selectedItems
        val arrayList3: ArrayList = ArrayList(collectionSizeOrDefault(list3, 10))
        val it5: Iterator<T> = list3.iterator()
        while (it5.hasNext()) {
        arrayList3.add(Integer.valueOf(((FirstLaunchListItem) it5.next()).getId()))
        selectedHows = arrayList3
        return
        if (i != 7) {
        return
        val list4: List<FirstLaunchListItem> = selectedItems
        val arrayList4: ArrayList = ArrayList(collectionSizeOrDefault(list4, 10))
        val it6: Iterator<T> = list4.iterator()
        while (it6.hasNext()) {
        arrayList4.add(Integer.valueOf(((FirstLaunchListItem) it6.next()).getId()))
        selectedWhys = arrayList4
    }
    fun onChangeTime(h: Int, m: Int): Unit {
        notificationTime = DailyNotificationTime(h, m)
    }
    fun onNameChanged(name: String): Unit {
        if (((FirstLaunchPageType) getOrNull(firstLaunchHelper.getScreensScenario(), currentScreenIndex)) == FirstLaunchPageType.NAME) {
        username = name
        presenter.presentContinueButtonEnabled(name.length() > 1)
    }
    fun onKeyboardStateChanged(visible: Boolean): Unit {
        presenter.presentKeyboardStateChanged(currentScreenIndex, visible)
    }
    fun notifyScreenChanged(): Unit {
        presenter.presentScreen(currentScreenIndex)
    }
}

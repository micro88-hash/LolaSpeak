package com.lolaspeak.lolaspeak.modules.custompractice.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItemProgress
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class CustomPracticeInteractor : CustomPracticeInteractorInput, CoroutineScope {
    private var k: ,
    private val NOT_FOUND_ANALYTICS_RESULT: String
    private val PAGINATION_THRESHOLD: Int
    fun fetchAiHistoryPage(pageToLoad: Int): Unit {
        Job launch$default
        isLoadingHistory.set(true)
        val job: Job = fetchHistoryItemsJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, CustomPracticeInteractor$fetchAiHistoryPage$1(this, pageToLoad, null), 2, null)
        fetchHistoryItemsJob = launch$default
    }
    fun presentFilteredHistoryItems(): Unit {
        if (historyPages.isEmpty()) {
        return
        val perPage: Int = ((AiSearchHistoryResponse) first((List) historyPages)).getPerPage()
        val list: List<AiSearchHistoryResponse> = historyPages
        val arrayList: List = ArrayList()
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        addAll(arrayList, ((AiSearchHistoryResponse) it.next()).getData())
        val list2: List = arrayList
        if (lastGeneratedAiContent != null && !list2.isEmpty()) {
        val generatedAiContentResponse: GeneratedAiContentResponse = (GeneratedAiContentResponse) first(list2)
        if (AiContentType.INSTANCE.parse(generatedAiContentResponse.getContentType()) == lastGeneratedAiContentType) {
        val content: GeneratedAiContent = generatedAiContentResponse.getContent()
        val title: String = content != null ? content.getTitle() : null
        val generatedAiContent: GeneratedAiContent = lastGeneratedAiContent
        if (Intrinsics.areEqual(title, generatedAiContent != null ? generatedAiContent.getTitle() : null)) {
        list2 = drop(list2, 1)
        val arrayList2: ArrayList = ArrayList()
        val i: Int = 0
        for (Object obj : list2) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val create: SearchHistoryItem = SearchHistoryItem.INSTANCE.create(i, (i / perPage) + 1, (GeneratedAiContentResponse) obj)
        if (create != null) {
        arrayList2.add(create)
        i = i2
        presenter.presentHistoryItems(arrayList2)
    }
    fun requestSearchHistoryItem(item: SearchHistoryItem): Unit {
        lastOpenedItem = item
        if (item.getAvailable()) {
        mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(item.getType().getTypeForAnalytics())
        switch (WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]) {
        case 1:
        presenter.presentChatPractice(item.getId(), localStorage.getSelectedChatDifficulty().toString())
        return
        case 2:
        presenter.presentPhrasePack(item.getId())
        return
        case 3:
        presenter.presentGrammarExercise(item.getId())
        return
        case 4:
        presenter.presentGrammarSpeaking(item.getId())
        return
        case 5:
        if (item.getStarted() && !item.getIds().isEmpty()) {
        presenter.presentWordsPractice(item.getIds())
        return
        } else {
        presenter.presentWordsToLearn(item.getId())
        return
        case 6:
        return
        default:
        throw NoWhenBranchMatchedException()
        showPaywall()
    }
    fun requestSelectedWordsPractice(wordsToLearnList: List<Integer>): Unit {
        if (wordsToLearnList.isEmpty()) {
        return
        presenter.presentWordsPractice(wordsToLearnList)
    }
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice): Unit {
        presenter.presentGrammarSpeaking(nextPractice.getId())
    }
    fun updateAfterPaywall(): Unit {
        launch(this, Dispatchers.getIO(), null, CustomPracticeInteractor$updateAfterPaywall$1(this, null), 2, null)
    }
    fun showPaywall(): Unit {
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        val paywallType: PaywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null
        if (paywallType == null || paywallType == PaywallType.NONE) {
        return
        if (paywallType == PaywallType.WINBACK_OFFER) {
        presenter.presentWinbackOffer()
        } else {
        presenter.presentPaywall()
    }
    fun loadHeaderData(): Unit {
        Job launch$default
        val job: Job = loadHeaderDataJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, CustomPracticeInteractor$loadHeaderData$1(this, null), 2, null)
        loadHeaderDataJob = launch$default
    }
    fun buildAiContentDisplayData(): AiContentDisplayData {
        GeneratedAiChatItem aiChatItem
        FreeSpeakingItemProgress progress
        GeneratedAiChatItem aiChatItem2
        GeneratedAiChatItem aiChatItem3
        String title
        GeneratedAiChatItem aiChatItem4
        String image
        GeneratedAiContentItem aiPronunciationItem
        GeneratedAiContentItemProgress progress2
        GeneratedAiContentItem aiPronunciationItem2
        GeneratedAiContentItemProgress progress3
        GeneratedAiContentItem aiPronunciationItem3
        String title2
        GeneratedAiContentItem aiGrammarExerciseItem
        GeneratedAiContent generatedAiContent
        GeneratedAiContentItem aiGrammarExerciseItem2
        GeneratedAiContentItemProgress progress4
        GeneratedAiContentItem aiGrammarExerciseItem3
        String title3
        GeneratedAiContentItem aiGrammarSpeakingItem
        GeneratedAiContentItemProgress progress5
        GeneratedAiContentItem aiGrammarSpeakingItem2
        GeneratedAiContentItemProgress progress6
        GeneratedAiContentItem aiGrammarSpeakingItem3
        String title4
        GeneratedAiContentItem aiWordsItem
        GeneratedAiContent generatedAiContent2
        GeneratedAiContentItem aiWordsItem2
        GeneratedAiContentItemProgress progress7
        GeneratedAiContentItem aiWordsItem3
        String title5
        val freeSpeakingItemProgress: FreeSpeakingItemProgress = null
        val i: Int = 0
        switch (WhenMappings.$EnumSwitchMapping$0[lastGeneratedAiContentType.ordinal()]) {
        case 1:
        val generatedAiContent3: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent3 != null ? generatedAiContent3.getAiChatItem() : null) == null) {
        return null
        val generatedAiContent4: GeneratedAiContent = lastGeneratedAiContent
        val str: String = (generatedAiContent4 == null || (aiChatItem4 = generatedAiContent4.getAiChatItem()) == null || (image = aiChatItem4.getImage()) == null) ? "" : image
        val generatedAiContent5: GeneratedAiContent = lastGeneratedAiContent
        val str2: String = (generatedAiContent5 == null || (title = generatedAiContent5.getTitle()) == null) ? "" : title
        val aiContentType: AiContentType = lastGeneratedAiContentType
        val generatedAiContent6: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent6 != null && (aiChatItem3 = generatedAiContent6.getAiChatItem()) != null) {
        freeSpeakingItemProgress = aiChatItem3.getProgress()
        val z: Boolean = freeSpeakingItemProgress != null
        val generatedAiContent7: GeneratedAiContent = lastGeneratedAiContent
        val goalsCount: Int = (generatedAiContent7 == null || (aiChatItem2 = generatedAiContent7.getAiChatItem()) == null) ? 0 : aiChatItem2.getGoalsCount()
        val generatedAiContent8: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent8 != null && (aiChatItem = generatedAiContent8.getAiChatItem()) != null && (progress = aiChatItem.getProgress()) != null) {
        i = progress.getGoalsPassed()
        return AiContentDisplayData(str, str2, aiContentType, z, goalsCount, i)
        case 2:
        val generatedAiContent9: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent9 != null ? generatedAiContent9.getAiPronunciationItem() : null) == null) {
        return null
        val generatedAiContent10: GeneratedAiContent = lastGeneratedAiContent
        val str3: String = (generatedAiContent10 == null || (title2 = generatedAiContent10.getTitle()) == null) ? "" : title2
        val aiContentType2: AiContentType = lastGeneratedAiContentType
        val generatedAiContent11: GeneratedAiContent = lastGeneratedAiContent
        val started: Boolean = (generatedAiContent11 == null || (aiPronunciationItem3 = generatedAiContent11.getAiPronunciationItem()) == null) ? false : aiPronunciationItem3.getStarted()
        val generatedAiContent12: GeneratedAiContent = lastGeneratedAiContent
        val total: Int = (generatedAiContent12 == null || (aiPronunciationItem2 = generatedAiContent12.getAiPronunciationItem()) == null || (progress3 = aiPronunciationItem2.getProgress()) == null) ? 0 : progress3.getTotal()
        val generatedAiContent13: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent13 != null && (aiPronunciationItem = generatedAiContent13.getAiPronunciationItem()) != null && (progress2 = aiPronunciationItem.getProgress()) != null) {
        i = progress2.getCompleted()
        return AiContentDisplayData("", str3, aiContentType2, started, total, i)
        case 3:
        val generatedAiContent14: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent14 != null ? generatedAiContent14.getAiGrammarExerciseItem() : null) == null) {
        return null
        val generatedAiContent15: GeneratedAiContent = lastGeneratedAiContent
        val str4: String = (generatedAiContent15 == null || (title3 = generatedAiContent15.getTitle()) == null) ? "" : title3
        val aiContentType3: AiContentType = lastGeneratedAiContentType
        val generatedAiContent16: GeneratedAiContent = lastGeneratedAiContent
        val started2: Boolean = (generatedAiContent16 == null || (aiGrammarExerciseItem3 = generatedAiContent16.getAiGrammarExerciseItem()) == null) ? false : aiGrammarExerciseItem3.getStarted()
        val generatedAiContent17: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent17 != null && (aiGrammarExerciseItem = generatedAiContent17.getAiGrammarExerciseItem()) != null && aiGrammarExerciseItem.getStarted() && (generatedAiContent = lastGeneratedAiContent) != null && (aiGrammarExerciseItem2 = generatedAiContent.getAiGrammarExerciseItem()) != null && (progress4 = aiGrammarExerciseItem2.getProgress()) != null) {
        i = progress4.getCompleted()
        return AiContentDisplayData("", str4, aiContentType3, started2, 1, i)
        case 4:
        val generatedAiContent18: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent18 != null ? generatedAiContent18.getAiGrammarSpeakingItem() : null) == null) {
        return null
        val generatedAiContent19: GeneratedAiContent = lastGeneratedAiContent
        val str5: String = (generatedAiContent19 == null || (title4 = generatedAiContent19.getTitle()) == null) ? "" : title4
        val aiContentType4: AiContentType = lastGeneratedAiContentType
        val generatedAiContent20: GeneratedAiContent = lastGeneratedAiContent
        val started3: Boolean = (generatedAiContent20 == null || (aiGrammarSpeakingItem3 = generatedAiContent20.getAiGrammarSpeakingItem()) == null) ? false : aiGrammarSpeakingItem3.getStarted()
        val generatedAiContent21: GeneratedAiContent = lastGeneratedAiContent
        val total2: Int = (generatedAiContent21 == null || (aiGrammarSpeakingItem2 = generatedAiContent21.getAiGrammarSpeakingItem()) == null || (progress6 = aiGrammarSpeakingItem2.getProgress()) == null) ? 0 : progress6.getTotal()
        val generatedAiContent22: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent22 != null && (aiGrammarSpeakingItem = generatedAiContent22.getAiGrammarSpeakingItem()) != null && (progress5 = aiGrammarSpeakingItem.getProgress()) != null) {
        i = progress5.getCompleted()
        return AiContentDisplayData("", str5, aiContentType4, started3, total2, i)
        case 5:
        val generatedAiContent23: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent23 != null ? generatedAiContent23.getAiWordsItem() : null) == null) {
        return null
        val generatedAiContent24: GeneratedAiContent = lastGeneratedAiContent
        val str6: String = (generatedAiContent24 == null || (title5 = generatedAiContent24.getTitle()) == null) ? "" : title5
        val aiContentType5: AiContentType = lastGeneratedAiContentType
        val generatedAiContent25: GeneratedAiContent = lastGeneratedAiContent
        val started4: Boolean = (generatedAiContent25 == null || (aiWordsItem3 = generatedAiContent25.getAiWordsItem()) == null) ? false : aiWordsItem3.getStarted()
        val generatedAiContent26: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent26 != null && (aiWordsItem = generatedAiContent26.getAiWordsItem()) != null && aiWordsItem.getStarted() && (generatedAiContent2 = lastGeneratedAiContent) != null && (aiWordsItem2 = generatedAiContent2.getAiWordsItem()) != null && (progress7 = aiWordsItem2.getProgress()) != null) {
        i = progress7.getCompleted()
        return AiContentDisplayData("", str6, aiContentType5, started4, 1, i)
        case 6:
        return null
        default:
        throw NoWhenBranchMatchedException()
    }
    fun getSearchPromptItems(withContentItem: Boolean): List<SearchPromptItem> {
        List emptyList
        String str
        String str2
        GeneratedAiContent generatedAiContent
        GeneratedAiChatItem aiChatItem
        if (lastGeneratedAiContent != null && withContentItem) {
        if (lastGeneratedAiContentType != AiContentType.AI_CHAT || (generatedAiContent = lastGeneratedAiContent) == null || (aiChatItem = generatedAiContent.getAiChatItem()) == null || (str = aiChatItem.getImage()) == null) {
        str = ""
        val generatedAiContent2: GeneratedAiContent = lastGeneratedAiContent
        if (generatedAiContent2 == null || (str2 = generatedAiContent2.getTitle()) == null) {
        str2 = ""
        emptyList = listOf(SearchPromptItem("", true, AiContentDisplayData(str, str2, lastGeneratedAiContentType)))
        } else {
        emptyList = emptyList()
        val list: List = emptyList
        val list2: List<String> = searchPromptsData
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list2, 10))
        val it: Iterator<T> = list2.iterator()
        while (it.hasNext()) {
        arrayList.add(SearchPromptItem((String) it.next(), false, null))
        return plus((Collection) list, (Iterable) arrayList)
    }
    fun searchTextChanged(text: String): Unit {
        val obj: String = trim((CharSequence) text).toString()
        currentSearchText = obj
        presenter.presentSendButtonVisibility(!isHistoryMode && obj.length() >= 3)
        presenter.presentClearButtonVisibility(isHistoryMode && currentSearchText.length() > 0)
    }
    fun requestSearchQuerySubmit(text: String): Unit {
        Job launch$default
        val obj: String = trim((CharSequence) text).toString()
        if (obj.length() < 3) {
        return
        isHistoryMode = true
        presenter.presentSearchErrorState(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.length() > 0)
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentHideKeyboard()
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        presenter.presentTopPromptsVisibility(false)
        presenter.presentGeneratedAiContentVisibility(false, false)
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentSkeletonVisibility(true)
        val job: Job = generationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, CustomPracticeInteractor$requestSearchQuerySubmit$1(this, obj, null), 2, null)
        generationJob = launch$default
    }
    fun schedulePromptItemsUpdate(): Unit {
        Job launch$default
        val job: Job = updatePromptsJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, CustomPracticeInteractor$schedulePromptItemsUpdate$1(this, null), 2, null)
        updatePromptsJob = launch$default
    }
    override suspend fun updatePromptItems(): Any {
        /*
        r6 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: CustomPracticeInteractor$updatePromptItems$1 = (com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: CustomPracticeInteractor$updatePromptItems$1 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1
        r0.<init>(r6, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L3d
        if (r2 == r4) goto L39
        if (r2 != r3) goto L31
        val r6: Any = r0.L$0
        val r6: AiContentSearchPromptsResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r6
        kotlin.ResultKt.throwOnFailure(r7)
        goto L72
        L31:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L39:
        kotlin.ResultKt.throwOnFailure(r7)
        goto L4b
        L3d:
        kotlin.ResultKt.throwOnFailure(r7)
        val r7: CustomPracticeNetworkingInput = r6.searchHistoryNetworking
        r0.label = r4
        val r7: Any = r7.getAiContentSearchPrompts(r0)
        if (r7 != r1) goto L4b
        goto L71
        L4b:
        val r7: AiContentSearchPromptsResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r7
        if (r7 == 0) goto L75
        val r2: List = r7.getData()
        r6.searchPromptsData = r2
        val r2: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()
        val r2: CoroutineContext = (kotlin.coroutines.CoroutineContext) r2
        val r4: CustomPracticeInteractor$updatePromptItems$2 = com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$2
        r5 = 0
        r4.<init>(r6, r5)
        val r4: Function2 = (kotlin.jvm.functions.Function2) r4
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
        r0.L$0 = r6
        r0.label = r3
        val r6: Any = kotlinx.coroutines.withContext(r2, r4, r0)
        if (r6 != r1) goto L72
        L71:
        return r1
        L72:
        val r6: Unit = kotlin.Unit
        return r6
        L75:
        val r6: Unit = kotlin.Unit
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.updatePromptItems(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun selectedTabChanged(position: Int): Unit {
        val byPosition: AiTabLayoutItemType = AiTabLayoutItemType.INSTANCE.getByPosition(position)
        selectedTabItem = byPosition
        presenter.presentSearchTypeIcon(byPosition)
    }
    fun requestLastGeneratedAiContent(): Unit {
        if (lastGeneratedAiContentAvailable) {
        mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(lastGeneratedAiContentType.getTypeForAnalytics())
        switch (WhenMappings.$EnumSwitchMapping$0[lastGeneratedAiContentType.ordinal()]) {
        case 1:
        val chatDifficulty: String = localStorage.getSelectedChatDifficulty().toString()
        val generatedAiContent: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent != null ? generatedAiContent.getAiChatItem() : null) != null) {
        val customPracticePresenterInput: CustomPracticePresenterInput = presenter
        val generatedAiContent2: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent2)
        val aiChatItem: GeneratedAiChatItem = generatedAiContent2.getAiChatItem()
        Intrinsics.checkNotNull(aiChatItem)
        customPracticePresenterInput.presentChatPractice(aiChatItem.getId(), chatDifficulty)
        return
        return
        case 2:
        val generatedAiContent3: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent3 != null ? generatedAiContent3.getAiPronunciationItem() : null) != null) {
        val customPracticePresenterInput2: CustomPracticePresenterInput = presenter
        val generatedAiContent4: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent4)
        val aiPronunciationItem: GeneratedAiContentItem = generatedAiContent4.getAiPronunciationItem()
        Intrinsics.checkNotNull(aiPronunciationItem)
        customPracticePresenterInput2.presentPhrasePack(aiPronunciationItem.getId())
        return
        return
        case 3:
        val generatedAiContent5: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent5 != null ? generatedAiContent5.getAiGrammarExerciseItem() : null) != null) {
        val customPracticePresenterInput3: CustomPracticePresenterInput = presenter
        val generatedAiContent6: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent6)
        val aiGrammarExerciseItem: GeneratedAiContentItem = generatedAiContent6.getAiGrammarExerciseItem()
        Intrinsics.checkNotNull(aiGrammarExerciseItem)
        customPracticePresenterInput3.presentGrammarExercise(aiGrammarExerciseItem.getId())
        return
        return
        case 4:
        val generatedAiContent7: GeneratedAiContent = lastGeneratedAiContent
        if ((generatedAiContent7 != null ? generatedAiContent7.getAiGrammarSpeakingItem() : null) != null) {
        val customPracticePresenterInput4: CustomPracticePresenterInput = presenter
        val generatedAiContent8: GeneratedAiContent = lastGeneratedAiContent
        Intrinsics.checkNotNull(generatedAiContent8)
        val aiGrammarSpeakingItem: GeneratedAiContentItem = generatedAiContent8.getAiGrammarSpeakingItem()
        Intrinsics.checkNotNull(aiGrammarSpeakingItem)
        customPracticePresenterInput4.presentGrammarSpeaking(aiGrammarSpeakingItem.getId())
        return
        return
        case 5:
        val generatedAiContent9: GeneratedAiContent = lastGeneratedAiContent
        val aiWordsItem: GeneratedAiContentItem = generatedAiContent9 != null ? generatedAiContent9.getAiWordsItem() : null
        if (aiWordsItem != null) {
        if (aiWordsItem.getStarted() && aiWordsItem.getIds() != null) {
        presenter.presentWordsPractice(aiWordsItem.getIds())
        return
        } else {
        presenter.presentWordsToLearn(aiWordsItem.getId())
        return
        return
        case 6:
        return
        default:
        throw NoWhenBranchMatchedException()
        showPaywall()
    }
    fun onPromptItemClicked(item: SearchPromptItem): Unit {
        if (item.isContentItem()) {
        if (isHistoryMode) {
        isContentBlockExpanded = true
        presenter.presentTopPromptItems(getSearchPromptItems(false))
        presenter.presentGeneratedAiContentVisibility(true, true)
        return
        val z: Boolean = !isContentBlockExpanded
        isContentBlockExpanded = true
        isHistoryMode = true
        presenter.presentHideKeyboard()
        presenter.presentSearchErrorState(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.length() > 0)
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        presenter.presentTopPromptsVisibility(true)
        presenter.presentTopPromptItems(getSearchPromptItems(false))
        presenter.presentGeneratedAiContentVisibility(true, z)
        return
        mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.getPromptText())
        presenter.presentSearchText(item.getPromptText())
        presenter.presentShowKeyboard()
    }
    fun requestClearText(): Unit {
        presenter.presentSearchText("")
        presenter.presentShowKeyboard()
    }
    fun onHistoryButtonClicked(): Unit {
        isHistoryMode = true
        presenter.presentHideKeyboard()
        presenter.presentHistoryButtonVisibility(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentSearchErrorState(false)
        presenter.presentSendButtonVisibility(false)
        presenter.presentClearButtonVisibility(currentSearchText.length() > 0)
        presenter.presentHistoryItemsVisibility(true)
        presenter.presentBottomPromptsVisibility(false)
        presenter.presentSearchTypeVisibility(false)
        val z: Boolean = (lastGeneratedAiContent == null || isContentBlockExpanded) ? false : true
        presenter.presentTopPromptItems(getSearchPromptItems(z))
        presenter.presentTopPromptsVisibility(true ^ getSearchPromptItems(z).isEmpty())
        presenter.presentGeneratedAiContentVisibility(isContentBlockExpanded, false)
    }
    fun onHistoryScrolledUp(): Unit {
        if (isContentBlockExpanded) {
        isContentBlockExpanded = false
        presenter.presentTopPromptItems(getSearchPromptItems(true))
        presenter.presentGeneratedAiContentVisibility(false, true)
    }
    fun onKeyboardShown(): Unit {
        if (isHistoryMode) {
        isHistoryMode = false
        val buildAiContentDisplayData: AiContentDisplayData = buildAiContentDisplayData()
        if (buildAiContentDisplayData != null && buildAiContentDisplayData.getCompleted() > 0) {
        isContentBlockExpanded = false
        presenter.presentSkeletonVisibility(false)
        presenter.presentHistoryItemsVisibility(false)
        presenter.presentGeneratedAiContentVisibility(false, false)
        presenter.presentTopPromptsVisibility(false)
        presenter.presentBottomPromptsVisibility(true)
        presenter.presentSearchTypeVisibility(true)
        presenter.presentHistoryButtonVisibility(totalHistoryItemCount > 0)
        presenter.presentSendButtonVisibility(currentSearchText.length() >= 3)
        presenter.presentClearButtonVisibility(false)
        presenter.presentNotFoundVisibility(false)
        presenter.presentSearchErrorState(false)
    }
}

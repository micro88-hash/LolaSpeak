package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItemProgress;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CustomPracticeInteractor.kt */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0001XB?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0016J\u0010\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020\u001bH\u0016J\b\u00103\u001a\u00020/H\u0016J\u0010\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020\u001bH\u0002J\b\u00106\u001a\u00020/H\u0002J\u0010\u00107\u001a\u00020/2\u0006\u00108\u001a\u00020\u001dH\u0016J\u0016\u00109\u001a\u00020/2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001b0*H\u0016J\u0010\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020/H\u0016J\b\u0010?\u001a\u00020/H\u0002J\b\u0010@\u001a\u00020/H\u0002J\n\u0010A\u001a\u0004\u0018\u00010BH\u0002J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020D0*2\u0006\u0010E\u001a\u00020'H\u0002J\u0010\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020\u000eH\u0016J\u0010\u0010H\u001a\u00020/2\u0006\u0010G\u001a\u00020\u000eH\u0016J\b\u0010I\u001a\u00020/H\u0002J\u000e\u0010J\u001a\u00020/H\u0082@¢\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020\u001bH\u0016J\b\u0010N\u001a\u00020/H\u0016J\u0010\u0010O\u001a\u00020/2\u0006\u00108\u001a\u00020DH\u0016J\b\u0010P\u001a\u00020/H\u0016J\b\u0010Q\u001a\u00020/H\u0016J\b\u0010R\u001a\u00020/H\u0016J\b\u0010S\u001a\u00020/H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u00020UX\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/interactor/CustomPracticeInteractor;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/interactor/CustomPracticeInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/custompractice/presenter/CustomPracticePresenterInput;", "searchHistoryNetworking", "Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "initialSearchText", "", "initialSelectedTab", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/custompractice/presenter/CustomPracticePresenterInput;Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;)V", "loadHeaderDataJob", "Lkotlinx/coroutines/Job;", "updatePromptsJob", "fetchHistoryItemsJob", "historyPages", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiSearchHistoryResponse;", "totalHistoryItemCount", "", "lastOpenedItem", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "isLoadingHistory", "Ljava/util/concurrent/atomic/AtomicBoolean;", "generationJob", "lastGeneratedAiContentType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "selectedTabItem", "lastGeneratedAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;", "lastGeneratedAiContentAvailable", "", "generationLimitExceeded", "searchPromptsData", "", "isHistoryMode", "isContentBlockExpanded", "currentSearchText", "initialize", "", "close", "checkNewPageNeeded", "lastVisibleItemPosition", "requestCurrentPageUpdate", "fetchAiHistoryPage", "pageToLoad", "presentFilteredHistoryItems", "requestSearchHistoryItem", "item", "requestSelectedWordsPractice", "wordsToLearnList", "requestGrammarNextPractice", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "updateAfterPaywall", "showPaywall", "loadHeaderData", "buildAiContentDisplayData", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "getSearchPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "withContentItem", "searchTextChanged", "text", "requestSearchQuerySubmit", "schedulePromptItemsUpdate", "updatePromptItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectedTabChanged", "position", "requestLastGeneratedAiContent", "onPromptItemClicked", "requestClearText", "onHistoryButtonClicked", "onHistoryScrolledUp", "onKeyboardShown", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticeInteractor implements CustomPracticeInteractorInput, CoroutineScope {
    private static final int MINIMAL_SEARCH_TERM_LENGTH = 3;
    private static final String NOT_FOUND_ANALYTICS_RESULT = "Not Found";
    private static final int PAGINATION_THRESHOLD = 5;
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private String currentSearchText;
    private Job fetchHistoryItemsJob;
    private Job generationJob;
    private boolean generationLimitExceeded;
    private final List<AiSearchHistoryResponse> historyPages;
    private final String initialSearchText;
    private final AiTabLayoutItemType initialSelectedTab;
    private boolean isContentBlockExpanded;
    private boolean isHistoryMode;
    private AtomicBoolean isLoadingHistory;
    private GeneratedAiContent lastGeneratedAiContent;
    private boolean lastGeneratedAiContentAvailable;
    private AiContentType lastGeneratedAiContentType;
    private SearchHistoryItem lastOpenedItem;
    private Job loadHeaderDataJob;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final CustomPracticePresenterInput presenter;
    private final CustomPracticeNetworkingInput searchHistoryNetworking;
    private List<String> searchPromptsData;
    private AiTabLayoutItemType selectedTabItem;
    private int totalHistoryItemCount;
    private Job updatePromptsJob;

    /* compiled from: CustomPracticeInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiContentType.values().length];
            try {
                iArr[AiContentType.AI_CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiContentType.PHRASES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiContentType.WORDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiContentType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public CustomPracticeInteractor(CustomPracticePresenterInput presenter, CustomPracticeNetworkingInput searchHistoryNetworking, PaywallServiceInput paywallService, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, String initialSearchText, AiTabLayoutItemType initialSelectedTab) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(searchHistoryNetworking, "searchHistoryNetworking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(initialSearchText, "initialSearchText");
        Intrinsics.checkNotNullParameter(initialSelectedTab, "initialSelectedTab");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.searchHistoryNetworking = searchHistoryNetworking;
        this.paywallService = paywallService;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.initialSearchText = initialSearchText;
        this.initialSelectedTab = initialSelectedTab;
        this.historyPages = new ArrayList();
        this.isLoadingHistory = new AtomicBoolean(false);
        this.lastGeneratedAiContentType = AiContentType.UNKNOWN;
        this.selectedTabItem = initialSelectedTab;
        this.searchPromptsData = CollectionsKt.emptyList();
        this.currentSearchText = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void initialize() {
        fetchAiHistoryPage(1);
        loadHeaderData();
        this.presenter.presentSearchText(this.initialSearchText);
        this.presenter.presentSearchTypeIcon(this.initialSelectedTab);
        this.presenter.presentSearchTypeTab(this.initialSelectedTab);
        this.presenter.presentShowKeyboard();
        this.presenter.presentHistoryItemsVisibility(false);
        this.presenter.presentGeneratedAiContentVisibility(false, false);
        this.presenter.presentHistoryButtonVisibility(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void checkNewPageNeeded(int lastVisibleItemPosition) {
        Iterator<T> it = this.historyPages.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((AiSearchHistoryResponse) it.next()).getData().size();
        }
        if (this.isLoadingHistory.get() || this.totalHistoryItemCount <= i || lastVisibleItemPosition < i - 5) {
            return;
        }
        fetchAiHistoryPage(this.historyPages.size() + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestCurrentPageUpdate() {
        SearchHistoryItem searchHistoryItem = this.lastOpenedItem;
        if (searchHistoryItem != null) {
            fetchAiHistoryPage(searchHistoryItem.getPage());
        }
        loadHeaderData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAiHistoryPage(int pageToLoad) {
        Job launch$default;
        this.isLoadingHistory.set(true);
        Job job = this.fetchHistoryItemsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new CustomPracticeInteractor$fetchAiHistoryPage$1(this, pageToLoad, null), 2, null);
        this.fetchHistoryItemsJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void presentFilteredHistoryItems() {
        if (this.historyPages.isEmpty()) {
            return;
        }
        int perPage = ((AiSearchHistoryResponse) CollectionsKt.first((List) this.historyPages)).getPerPage();
        List<AiSearchHistoryResponse> list = this.historyPages;
        List arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((AiSearchHistoryResponse) it.next()).getData());
        }
        List list2 = arrayList;
        if (this.lastGeneratedAiContent != null && !list2.isEmpty()) {
            GeneratedAiContentResponse generatedAiContentResponse = (GeneratedAiContentResponse) CollectionsKt.first(list2);
            if (AiContentType.INSTANCE.parse(generatedAiContentResponse.getContentType()) == this.lastGeneratedAiContentType) {
                GeneratedAiContent content = generatedAiContentResponse.getContent();
                String title = content != null ? content.getTitle() : null;
                GeneratedAiContent generatedAiContent = this.lastGeneratedAiContent;
                if (Intrinsics.areEqual(title, generatedAiContent != null ? generatedAiContent.getTitle() : null)) {
                    list2 = CollectionsKt.drop(list2, 1);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SearchHistoryItem create = SearchHistoryItem.INSTANCE.create(i, (i / perPage) + 1, (GeneratedAiContentResponse) obj);
            if (create != null) {
                arrayList2.add(create);
            }
            i = i2;
        }
        this.presenter.presentHistoryItems(arrayList2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestSearchHistoryItem(SearchHistoryItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.lastOpenedItem = item;
        if (item.getAvailable()) {
            this.mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(item.getType().getTypeForAnalytics());
            switch (WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]) {
                case 1:
                    this.presenter.presentChatPractice(item.getId(), this.localStorage.getSelectedChatDifficulty().toString());
                    return;
                case 2:
                    this.presenter.presentPhrasePack(item.getId());
                    return;
                case 3:
                    this.presenter.presentGrammarExercise(item.getId());
                    return;
                case 4:
                    this.presenter.presentGrammarSpeaking(item.getId());
                    return;
                case 5:
                    if (item.getStarted() && !item.getIds().isEmpty()) {
                        this.presenter.presentWordsPractice(item.getIds());
                        return;
                    } else {
                        this.presenter.presentWordsToLearn(item.getId());
                        return;
                    }
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        showPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestSelectedWordsPractice(List<Integer> wordsToLearnList) {
        Intrinsics.checkNotNullParameter(wordsToLearnList, "wordsToLearnList");
        if (wordsToLearnList.isEmpty()) {
            return;
        }
        this.presenter.presentWordsPractice(wordsToLearnList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestGrammarNextPractice(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        this.presenter.presentGrammarSpeaking(nextPractice.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void updateAfterPaywall() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new CustomPracticeInteractor$updateAfterPaywall$1(this, null), 2, null);
    }

    private final void showPaywall() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadHeaderData() {
        Job launch$default;
        Job job = this.loadHeaderDataJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new CustomPracticeInteractor$loadHeaderData$1(this, null), 2, null);
        this.loadHeaderDataJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiContentDisplayData buildAiContentDisplayData() {
        GeneratedAiChatItem aiChatItem;
        FreeSpeakingItemProgress progress;
        GeneratedAiChatItem aiChatItem2;
        GeneratedAiChatItem aiChatItem3;
        String title;
        GeneratedAiChatItem aiChatItem4;
        String image;
        GeneratedAiContentItem aiPronunciationItem;
        GeneratedAiContentItemProgress progress2;
        GeneratedAiContentItem aiPronunciationItem2;
        GeneratedAiContentItemProgress progress3;
        GeneratedAiContentItem aiPronunciationItem3;
        String title2;
        GeneratedAiContentItem aiGrammarExerciseItem;
        GeneratedAiContent generatedAiContent;
        GeneratedAiContentItem aiGrammarExerciseItem2;
        GeneratedAiContentItemProgress progress4;
        GeneratedAiContentItem aiGrammarExerciseItem3;
        String title3;
        GeneratedAiContentItem aiGrammarSpeakingItem;
        GeneratedAiContentItemProgress progress5;
        GeneratedAiContentItem aiGrammarSpeakingItem2;
        GeneratedAiContentItemProgress progress6;
        GeneratedAiContentItem aiGrammarSpeakingItem3;
        String title4;
        GeneratedAiContentItem aiWordsItem;
        GeneratedAiContent generatedAiContent2;
        GeneratedAiContentItem aiWordsItem2;
        GeneratedAiContentItemProgress progress7;
        GeneratedAiContentItem aiWordsItem3;
        String title5;
        FreeSpeakingItemProgress freeSpeakingItemProgress = null;
        int i = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[this.lastGeneratedAiContentType.ordinal()]) {
            case 1:
                GeneratedAiContent generatedAiContent3 = this.lastGeneratedAiContent;
                if ((generatedAiContent3 != null ? generatedAiContent3.getAiChatItem() : null) == null) {
                    return null;
                }
                GeneratedAiContent generatedAiContent4 = this.lastGeneratedAiContent;
                String str = (generatedAiContent4 == null || (aiChatItem4 = generatedAiContent4.getAiChatItem()) == null || (image = aiChatItem4.getImage()) == null) ? "" : image;
                GeneratedAiContent generatedAiContent5 = this.lastGeneratedAiContent;
                String str2 = (generatedAiContent5 == null || (title = generatedAiContent5.getTitle()) == null) ? "" : title;
                AiContentType aiContentType = this.lastGeneratedAiContentType;
                GeneratedAiContent generatedAiContent6 = this.lastGeneratedAiContent;
                if (generatedAiContent6 != null && (aiChatItem3 = generatedAiContent6.getAiChatItem()) != null) {
                    freeSpeakingItemProgress = aiChatItem3.getProgress();
                }
                boolean z = freeSpeakingItemProgress != null;
                GeneratedAiContent generatedAiContent7 = this.lastGeneratedAiContent;
                int goalsCount = (generatedAiContent7 == null || (aiChatItem2 = generatedAiContent7.getAiChatItem()) == null) ? 0 : aiChatItem2.getGoalsCount();
                GeneratedAiContent generatedAiContent8 = this.lastGeneratedAiContent;
                if (generatedAiContent8 != null && (aiChatItem = generatedAiContent8.getAiChatItem()) != null && (progress = aiChatItem.getProgress()) != null) {
                    i = progress.getGoalsPassed();
                }
                return new AiContentDisplayData(str, str2, aiContentType, z, goalsCount, i);
            case 2:
                GeneratedAiContent generatedAiContent9 = this.lastGeneratedAiContent;
                if ((generatedAiContent9 != null ? generatedAiContent9.getAiPronunciationItem() : null) == null) {
                    return null;
                }
                GeneratedAiContent generatedAiContent10 = this.lastGeneratedAiContent;
                String str3 = (generatedAiContent10 == null || (title2 = generatedAiContent10.getTitle()) == null) ? "" : title2;
                AiContentType aiContentType2 = this.lastGeneratedAiContentType;
                GeneratedAiContent generatedAiContent11 = this.lastGeneratedAiContent;
                boolean started = (generatedAiContent11 == null || (aiPronunciationItem3 = generatedAiContent11.getAiPronunciationItem()) == null) ? false : aiPronunciationItem3.getStarted();
                GeneratedAiContent generatedAiContent12 = this.lastGeneratedAiContent;
                int total = (generatedAiContent12 == null || (aiPronunciationItem2 = generatedAiContent12.getAiPronunciationItem()) == null || (progress3 = aiPronunciationItem2.getProgress()) == null) ? 0 : progress3.getTotal();
                GeneratedAiContent generatedAiContent13 = this.lastGeneratedAiContent;
                if (generatedAiContent13 != null && (aiPronunciationItem = generatedAiContent13.getAiPronunciationItem()) != null && (progress2 = aiPronunciationItem.getProgress()) != null) {
                    i = progress2.getCompleted();
                }
                return new AiContentDisplayData("", str3, aiContentType2, started, total, i);
            case 3:
                GeneratedAiContent generatedAiContent14 = this.lastGeneratedAiContent;
                if ((generatedAiContent14 != null ? generatedAiContent14.getAiGrammarExerciseItem() : null) == null) {
                    return null;
                }
                GeneratedAiContent generatedAiContent15 = this.lastGeneratedAiContent;
                String str4 = (generatedAiContent15 == null || (title3 = generatedAiContent15.getTitle()) == null) ? "" : title3;
                AiContentType aiContentType3 = this.lastGeneratedAiContentType;
                GeneratedAiContent generatedAiContent16 = this.lastGeneratedAiContent;
                boolean started2 = (generatedAiContent16 == null || (aiGrammarExerciseItem3 = generatedAiContent16.getAiGrammarExerciseItem()) == null) ? false : aiGrammarExerciseItem3.getStarted();
                GeneratedAiContent generatedAiContent17 = this.lastGeneratedAiContent;
                if (generatedAiContent17 != null && (aiGrammarExerciseItem = generatedAiContent17.getAiGrammarExerciseItem()) != null && aiGrammarExerciseItem.getStarted() && (generatedAiContent = this.lastGeneratedAiContent) != null && (aiGrammarExerciseItem2 = generatedAiContent.getAiGrammarExerciseItem()) != null && (progress4 = aiGrammarExerciseItem2.getProgress()) != null) {
                    i = progress4.getCompleted();
                }
                return new AiContentDisplayData("", str4, aiContentType3, started2, 1, i);
            case 4:
                GeneratedAiContent generatedAiContent18 = this.lastGeneratedAiContent;
                if ((generatedAiContent18 != null ? generatedAiContent18.getAiGrammarSpeakingItem() : null) == null) {
                    return null;
                }
                GeneratedAiContent generatedAiContent19 = this.lastGeneratedAiContent;
                String str5 = (generatedAiContent19 == null || (title4 = generatedAiContent19.getTitle()) == null) ? "" : title4;
                AiContentType aiContentType4 = this.lastGeneratedAiContentType;
                GeneratedAiContent generatedAiContent20 = this.lastGeneratedAiContent;
                boolean started3 = (generatedAiContent20 == null || (aiGrammarSpeakingItem3 = generatedAiContent20.getAiGrammarSpeakingItem()) == null) ? false : aiGrammarSpeakingItem3.getStarted();
                GeneratedAiContent generatedAiContent21 = this.lastGeneratedAiContent;
                int total2 = (generatedAiContent21 == null || (aiGrammarSpeakingItem2 = generatedAiContent21.getAiGrammarSpeakingItem()) == null || (progress6 = aiGrammarSpeakingItem2.getProgress()) == null) ? 0 : progress6.getTotal();
                GeneratedAiContent generatedAiContent22 = this.lastGeneratedAiContent;
                if (generatedAiContent22 != null && (aiGrammarSpeakingItem = generatedAiContent22.getAiGrammarSpeakingItem()) != null && (progress5 = aiGrammarSpeakingItem.getProgress()) != null) {
                    i = progress5.getCompleted();
                }
                return new AiContentDisplayData("", str5, aiContentType4, started3, total2, i);
            case 5:
                GeneratedAiContent generatedAiContent23 = this.lastGeneratedAiContent;
                if ((generatedAiContent23 != null ? generatedAiContent23.getAiWordsItem() : null) == null) {
                    return null;
                }
                GeneratedAiContent generatedAiContent24 = this.lastGeneratedAiContent;
                String str6 = (generatedAiContent24 == null || (title5 = generatedAiContent24.getTitle()) == null) ? "" : title5;
                AiContentType aiContentType5 = this.lastGeneratedAiContentType;
                GeneratedAiContent generatedAiContent25 = this.lastGeneratedAiContent;
                boolean started4 = (generatedAiContent25 == null || (aiWordsItem3 = generatedAiContent25.getAiWordsItem()) == null) ? false : aiWordsItem3.getStarted();
                GeneratedAiContent generatedAiContent26 = this.lastGeneratedAiContent;
                if (generatedAiContent26 != null && (aiWordsItem = generatedAiContent26.getAiWordsItem()) != null && aiWordsItem.getStarted() && (generatedAiContent2 = this.lastGeneratedAiContent) != null && (aiWordsItem2 = generatedAiContent2.getAiWordsItem()) != null && (progress7 = aiWordsItem2.getProgress()) != null) {
                    i = progress7.getCompleted();
                }
                return new AiContentDisplayData("", str6, aiContentType5, started4, 1, i);
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SearchPromptItem> getSearchPromptItems(boolean withContentItem) {
        List emptyList;
        String str;
        String str2;
        GeneratedAiContent generatedAiContent;
        GeneratedAiChatItem aiChatItem;
        if (this.lastGeneratedAiContent != null && withContentItem) {
            if (this.lastGeneratedAiContentType != AiContentType.AI_CHAT || (generatedAiContent = this.lastGeneratedAiContent) == null || (aiChatItem = generatedAiContent.getAiChatItem()) == null || (str = aiChatItem.getImage()) == null) {
                str = "";
            }
            GeneratedAiContent generatedAiContent2 = this.lastGeneratedAiContent;
            if (generatedAiContent2 == null || (str2 = generatedAiContent2.getTitle()) == null) {
                str2 = "";
            }
            emptyList = CollectionsKt.listOf(new SearchPromptItem("", true, new AiContentDisplayData(str, str2, this.lastGeneratedAiContentType)));
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        List list = emptyList;
        List<String> list2 = this.searchPromptsData;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SearchPromptItem((String) it.next(), false, null));
        }
        return CollectionsKt.plus((Collection) list, (Iterable) arrayList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void searchTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String obj = StringsKt.trim((CharSequence) text).toString();
        this.currentSearchText = obj;
        this.presenter.presentSendButtonVisibility(!this.isHistoryMode && obj.length() >= 3);
        this.presenter.presentClearButtonVisibility(this.isHistoryMode && this.currentSearchText.length() > 0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestSearchQuerySubmit(String text) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(text, "text");
        String obj = StringsKt.trim((CharSequence) text).toString();
        if (obj.length() < 3) {
            return;
        }
        this.isHistoryMode = true;
        this.presenter.presentSearchErrorState(false);
        this.presenter.presentSendButtonVisibility(false);
        this.presenter.presentClearButtonVisibility(this.currentSearchText.length() > 0);
        this.presenter.presentHistoryButtonVisibility(false);
        this.presenter.presentHideKeyboard();
        this.presenter.presentBottomPromptsVisibility(false);
        this.presenter.presentSearchTypeVisibility(false);
        this.presenter.presentTopPromptsVisibility(false);
        this.presenter.presentGeneratedAiContentVisibility(false, false);
        this.presenter.presentHistoryItemsVisibility(true);
        this.presenter.presentSkeletonVisibility(true);
        Job job = this.generationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new CustomPracticeInteractor$requestSearchQuerySubmit$1(this, obj, null), 2, null);
        this.generationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void schedulePromptItemsUpdate() {
        Job launch$default;
        Job job = this.updatePromptsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new CustomPracticeInteractor$schedulePromptItemsUpdate$1(this, null), 2, null);
        this.updatePromptsJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updatePromptItems(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1 r0 = (com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1 r0 = new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse r6 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L72
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput r7 = r6.searchHistoryNetworking
            r0.label = r4
            java.lang.Object r7 = r7.getAiContentSearchPrompts(r0)
            if (r7 != r1) goto L4b
            goto L71
        L4b:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse r7 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r7
            if (r7 == 0) goto L75
            java.util.List r2 = r7.getData()
            r6.searchPromptsData = r2
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$2 r4 = new com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor$updatePromptItems$2
            r5 = 0
            r4.<init>(r6, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r6 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L75:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor.updatePromptItems(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void selectedTabChanged(int position) {
        AiTabLayoutItemType byPosition = AiTabLayoutItemType.INSTANCE.getByPosition(position);
        this.selectedTabItem = byPosition;
        this.presenter.presentSearchTypeIcon(byPosition);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestLastGeneratedAiContent() {
        if (this.lastGeneratedAiContentAvailable) {
            this.mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(this.lastGeneratedAiContentType.getTypeForAnalytics());
            switch (WhenMappings.$EnumSwitchMapping$0[this.lastGeneratedAiContentType.ordinal()]) {
                case 1:
                    String chatDifficulty = this.localStorage.getSelectedChatDifficulty().toString();
                    GeneratedAiContent generatedAiContent = this.lastGeneratedAiContent;
                    if ((generatedAiContent != null ? generatedAiContent.getAiChatItem() : null) != null) {
                        CustomPracticePresenterInput customPracticePresenterInput = this.presenter;
                        GeneratedAiContent generatedAiContent2 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent2);
                        GeneratedAiChatItem aiChatItem = generatedAiContent2.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem);
                        customPracticePresenterInput.presentChatPractice(aiChatItem.getId(), chatDifficulty);
                        return;
                    }
                    return;
                case 2:
                    GeneratedAiContent generatedAiContent3 = this.lastGeneratedAiContent;
                    if ((generatedAiContent3 != null ? generatedAiContent3.getAiPronunciationItem() : null) != null) {
                        CustomPracticePresenterInput customPracticePresenterInput2 = this.presenter;
                        GeneratedAiContent generatedAiContent4 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent4);
                        GeneratedAiContentItem aiPronunciationItem = generatedAiContent4.getAiPronunciationItem();
                        Intrinsics.checkNotNull(aiPronunciationItem);
                        customPracticePresenterInput2.presentPhrasePack(aiPronunciationItem.getId());
                        return;
                    }
                    return;
                case 3:
                    GeneratedAiContent generatedAiContent5 = this.lastGeneratedAiContent;
                    if ((generatedAiContent5 != null ? generatedAiContent5.getAiGrammarExerciseItem() : null) != null) {
                        CustomPracticePresenterInput customPracticePresenterInput3 = this.presenter;
                        GeneratedAiContent generatedAiContent6 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent6);
                        GeneratedAiContentItem aiGrammarExerciseItem = generatedAiContent6.getAiGrammarExerciseItem();
                        Intrinsics.checkNotNull(aiGrammarExerciseItem);
                        customPracticePresenterInput3.presentGrammarExercise(aiGrammarExerciseItem.getId());
                        return;
                    }
                    return;
                case 4:
                    GeneratedAiContent generatedAiContent7 = this.lastGeneratedAiContent;
                    if ((generatedAiContent7 != null ? generatedAiContent7.getAiGrammarSpeakingItem() : null) != null) {
                        CustomPracticePresenterInput customPracticePresenterInput4 = this.presenter;
                        GeneratedAiContent generatedAiContent8 = this.lastGeneratedAiContent;
                        Intrinsics.checkNotNull(generatedAiContent8);
                        GeneratedAiContentItem aiGrammarSpeakingItem = generatedAiContent8.getAiGrammarSpeakingItem();
                        Intrinsics.checkNotNull(aiGrammarSpeakingItem);
                        customPracticePresenterInput4.presentGrammarSpeaking(aiGrammarSpeakingItem.getId());
                        return;
                    }
                    return;
                case 5:
                    GeneratedAiContent generatedAiContent9 = this.lastGeneratedAiContent;
                    GeneratedAiContentItem aiWordsItem = generatedAiContent9 != null ? generatedAiContent9.getAiWordsItem() : null;
                    if (aiWordsItem != null) {
                        if (aiWordsItem.getStarted() && aiWordsItem.getIds() != null) {
                            this.presenter.presentWordsPractice(aiWordsItem.getIds());
                            return;
                        } else {
                            this.presenter.presentWordsToLearn(aiWordsItem.getId());
                            return;
                        }
                    }
                    return;
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        showPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void onPromptItemClicked(SearchPromptItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isContentItem()) {
            if (this.isHistoryMode) {
                this.isContentBlockExpanded = true;
                this.presenter.presentTopPromptItems(getSearchPromptItems(false));
                this.presenter.presentGeneratedAiContentVisibility(true, true);
                return;
            }
            boolean z = !this.isContentBlockExpanded;
            this.isContentBlockExpanded = true;
            this.isHistoryMode = true;
            this.presenter.presentHideKeyboard();
            this.presenter.presentSearchErrorState(false);
            this.presenter.presentNotFoundVisibility(false);
            this.presenter.presentHistoryButtonVisibility(false);
            this.presenter.presentSendButtonVisibility(false);
            this.presenter.presentClearButtonVisibility(this.currentSearchText.length() > 0);
            this.presenter.presentHistoryItemsVisibility(true);
            this.presenter.presentBottomPromptsVisibility(false);
            this.presenter.presentSearchTypeVisibility(false);
            this.presenter.presentTopPromptsVisibility(true);
            this.presenter.presentTopPromptItems(getSearchPromptItems(false));
            this.presenter.presentGeneratedAiContentVisibility(true, z);
            return;
        }
        this.mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.getPromptText());
        this.presenter.presentSearchText(item.getPromptText());
        this.presenter.presentShowKeyboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void requestClearText() {
        this.presenter.presentSearchText("");
        this.presenter.presentShowKeyboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void onHistoryButtonClicked() {
        this.isHistoryMode = true;
        this.presenter.presentHideKeyboard();
        this.presenter.presentHistoryButtonVisibility(false);
        this.presenter.presentNotFoundVisibility(false);
        this.presenter.presentSearchErrorState(false);
        this.presenter.presentSendButtonVisibility(false);
        this.presenter.presentClearButtonVisibility(this.currentSearchText.length() > 0);
        this.presenter.presentHistoryItemsVisibility(true);
        this.presenter.presentBottomPromptsVisibility(false);
        this.presenter.presentSearchTypeVisibility(false);
        boolean z = (this.lastGeneratedAiContent == null || this.isContentBlockExpanded) ? false : true;
        this.presenter.presentTopPromptItems(getSearchPromptItems(z));
        this.presenter.presentTopPromptsVisibility(true ^ getSearchPromptItems(z).isEmpty());
        this.presenter.presentGeneratedAiContentVisibility(this.isContentBlockExpanded, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void onHistoryScrolledUp() {
        if (this.isContentBlockExpanded) {
            this.isContentBlockExpanded = false;
            this.presenter.presentTopPromptItems(getSearchPromptItems(true));
            this.presenter.presentGeneratedAiContentVisibility(false, true);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
    public void onKeyboardShown() {
        if (this.isHistoryMode) {
            this.isHistoryMode = false;
            AiContentDisplayData buildAiContentDisplayData = buildAiContentDisplayData();
            if (buildAiContentDisplayData != null && buildAiContentDisplayData.getCompleted() > 0) {
                this.isContentBlockExpanded = false;
            }
            this.presenter.presentSkeletonVisibility(false);
            this.presenter.presentHistoryItemsVisibility(false);
            this.presenter.presentGeneratedAiContentVisibility(false, false);
            this.presenter.presentTopPromptsVisibility(false);
            this.presenter.presentBottomPromptsVisibility(true);
            this.presenter.presentSearchTypeVisibility(true);
            this.presenter.presentHistoryButtonVisibility(this.totalHistoryItemCount > 0);
        }
        this.presenter.presentSendButtonVisibility(this.currentSearchText.length() >= 3);
        this.presenter.presentClearButtonVisibility(false);
        this.presenter.presentNotFoundVisibility(false);
        this.presenter.presentSearchErrorState(false);
    }
}

package com.lolaspeak.lolaspeak.modules.wordslist.interactor;

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WordsListInteractor.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000202H\u0002J\u0010\u00104\u001a\u0002022\u0006\u0010-\u001a\u00020 H\u0016J\b\u00105\u001a\u000202H\u0016J\u0010\u00106\u001a\u0002022\u0006\u00107\u001a\u00020 H\u0016J\u0010\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\u0014H\u0016J\u0010\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u000202H\u0016J\b\u0010=\u001a\u000202H\u0016J\b\u0010>\u001a\u000202H\u0016J\b\u0010?\u001a\u000202H\u0016J\u0018\u0010@\u001a\u0002022\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0016J\b\u0010C\u001a\u000202H\u0016J\b\u0010D\u001a\u000202H\u0002J\b\u0010E\u001a\u000202H\u0016J\u0010\u0010F\u001a\u0002022\u0006\u00109\u001a\u00020\u0014H\u0016J\b\u0010G\u001a\u000202H\u0016J\b\u0010H\u001a\u000202H\u0016J\b\u0010I\u001a\u000202H\u0016J\u0010\u0010J\u001a\u0002022\u0006\u0010K\u001a\u00020LH\u0016J\b\u0010M\u001a\u000202H\u0016J\b\u0010N\u001a\u000202H\u0002J'\u0010O\u001a\u0002022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010#H\u0016¢\u0006\u0002\u0010QJ\u0010\u0010R\u001a\u0002022\u0006\u00107\u001a\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0012\u0010S\u001a\u00020TX\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/interactor/WordsListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/interactor/WordsListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/wordslist/presenter/WordsListPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "activitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packIcon", "packEmoji", "difficulty", "wordsCount", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordslist/presenter/WordsListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "translationsEnabled", "", "feedbackRequested", "feedbackWords", "", "feedbackPackId", "Ljava/lang/Integer;", "fetchItemsJob", "Lkotlinx/coroutines/Job;", "wordsItems", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "secondsNextPractice", "", "practiceAvailable", "canShowWidgetPicker", "hasWordsAvailableForPractice", "getHasWordsAvailableForPractice", "()Z", "initialize", "", "checkXpChange", "setCanShowWidgetPicker", "showFeedback", "trackDailyWordsWidgetModalResult", "result", "requestDeleteItem", "position", "wordItemClicked", "item", "requestWordsUserPackMenuModal", "requestDeleteCollectionAlert", "requestDeleteCollection", "requestRenameCollection", "requestCollectionDataUpdate", "newTitle", "newEmoji", "wordsTimerFinished", "fetchItems", "close", "requestPlay", "requestStop", "requestAudioFinished", "requestSortModal", "requestSort", "sortKind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "requestWordsPractice", "showPaywall", "requestFeedback", "words", "(Ljava/lang/Integer;Ljava/util/List;)V", "sendFiveStarRateResult", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListInteractor implements WordsListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Source activitySource;
    private boolean canShowWidgetPicker;
    private final String difficulty;
    private Integer feedbackPackId;
    private boolean feedbackRequested;
    private List<Integer> feedbackWords;
    private Job fetchItemsJob;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WordsListNetworkingInput networking;
    private String packEmoji;
    private final String packIcon;
    private final int packId;
    private String packTitle;
    private final PaywallServiceInput paywallService;
    private boolean practiceAvailable;
    private final WordsListPresenterInput presenter;
    private long secondsNextPractice;
    private final boolean translationsEnabled;
    private final UserInput user;
    private final WordsCollectionKind wordsCollectionKind;
    private final int wordsCount;
    private List<WordListItem> wordsItems;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsListInteractor(WordsListPresenterInput presenter, WordsListNetworkingInput networking, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, Source activitySource, WordsCollectionKind wordsCollectionKind, int i, String packTitle, String packIcon, String packEmoji, String difficulty, int i2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(activitySource, "activitySource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packIcon, "packIcon");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.activitySource = activitySource;
        this.wordsCollectionKind = wordsCollectionKind;
        this.packId = i;
        this.packTitle = packTitle;
        this.packIcon = packIcon;
        this.packEmoji = packEmoji;
        this.difficulty = difficulty;
        this.wordsCount = i2;
        this.user = new User();
        this.translationsEnabled = !Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
        this.wordsItems = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasWordsAvailableForPractice() {
        List<WordListItem> list = this.wordsItems;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((WordListItem) it.next()).isAvailableForPractice()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void initialize() {
        fetchItems();
        checkXpChange();
        if (this.feedbackRequested) {
            boolean z = false;
            this.feedbackRequested = false;
            int wordsPracticeCount = this.localStorage.getWordsPracticeCount(this.user.getId());
            if ((wordsPracticeCount - 1) % 15 == 0 && !this.localStorage.getDailyWordsWidgetModalShown(this.user.getId(), wordsPracticeCount)) {
                z = true;
            }
            if (this.canShowWidgetPicker && z) {
                this.localStorage.setDailyWordsWidgetModalShown(this.user.getId(), wordsPracticeCount, true);
                this.presenter.presentDailyWordsWidgetModal();
            } else {
                showFeedback();
            }
        }
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsListInteractor$checkXpChange$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void setCanShowWidgetPicker(boolean canShowWidgetPicker) {
        this.canShowWidgetPicker = canShowWidgetPicker;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void showFeedback() {
        if (this.localStorage.getFirstWordsFeedbackShown(this.user.getId())) {
            this.presenter.presentFiveStarRateModal();
        } else {
            this.localStorage.setFirstWordsFeedbackShown(this.user.getId(), true);
            this.presenter.presentFirstWordsFeedbackModal(this.packId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void trackDailyWordsWidgetModalResult(boolean result) {
        if (result) {
            this.mixpanelAnalytics.WIDGET_ADD(Source.WORDS);
        } else {
            this.mixpanelAnalytics.WIDGET_SKIP(Source.WORDS);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestDeleteItem(int position) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsListInteractor$requestDeleteItem$1(this, position, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void wordItemClicked(WordListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isAvailableForPractice()) {
            return;
        }
        this.presenter.presentWordInReviewHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestWordsUserPackMenuModal() {
        this.presenter.presentWordsUserPackMenuModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestDeleteCollectionAlert() {
        this.presenter.presentDeleteCollectionAlert(this.packTitle);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestDeleteCollection() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsListInteractor$requestDeleteCollection$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestRenameCollection() {
        if (this.packId == 0 || this.packTitle.length() <= 0 || this.packEmoji.length() <= 0) {
            return;
        }
        this.presenter.presentRenameCollection(this.packId, this.packTitle, this.packEmoji);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestCollectionDataUpdate(String newTitle, String newEmoji) {
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        Intrinsics.checkNotNullParameter(newEmoji, "newEmoji");
        this.packTitle = newTitle;
        this.packEmoji = newEmoji;
        this.presenter.presentWordItems(this.wordsCollectionKind, newTitle, this.packIcon, newEmoji, this.wordsItems, this.practiceAvailable, this.secondsNextPractice, getHasWordsAvailableForPractice());
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void wordsTimerFinished() {
        this.practiceAvailable = true;
        this.secondsNextPractice = 0L;
        this.presenter.presentWordItems(this.wordsCollectionKind, this.packTitle, this.packIcon, this.packEmoji, this.wordsItems, true, 0L, getHasWordsAvailableForPractice());
    }

    private final void fetchItems() {
        Job launch$default;
        Job job = this.fetchItemsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsListInteractor$fetchItems$1(this, null), 2, null);
        this.fetchItemsJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestPlay(int position) {
        WordListItem wordListItem;
        List list = CollectionsKt.toList(this.wordsItems);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(WordListItem.copy$default((WordListItem) it.next(), 0, null, 0, 0, false, null, null, null, false, false, null, false, false, 8191, null));
        }
        ArrayList arrayList2 = arrayList;
        this.wordsItems = arrayList2;
        Iterator it2 = arrayList2.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (((WordListItem) it2.next()).isPlaying()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1 && (wordListItem = (WordListItem) CollectionsKt.getOrNull(this.wordsItems, i)) != null) {
            wordListItem.setPlaying(false);
        }
        WordListItem wordListItem2 = (WordListItem) CollectionsKt.getOrNull(this.wordsItems, position);
        if (wordListItem2 != null && wordListItem2.getVoiceOver().length() > 0) {
            wordListItem2.setPlaying(true);
            this.presenter.presentPlay(wordListItem2.getVoiceOver());
        }
        if (i == -1 && wordListItem2 == null) {
            return;
        }
        this.presenter.presentItemUpdate(this.wordsItems);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestStop() {
        requestAudioFinished();
        this.presenter.presentStop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestAudioFinished() {
        List list = CollectionsKt.toList(this.wordsItems);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(WordListItem.copy$default((WordListItem) it.next(), 0, null, 0, 0, false, null, null, null, false, false, null, false, false, 8191, null));
        }
        ArrayList arrayList2 = arrayList;
        this.wordsItems = arrayList2;
        Iterator it2 = arrayList2.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (((WordListItem) it2.next()).isPlaying()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            WordListItem wordListItem = (WordListItem) CollectionsKt.getOrNull(this.wordsItems, i);
            if (wordListItem != null) {
                wordListItem.setPlaying(false);
            }
            this.presenter.presentItemUpdate(this.wordsItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestSortModal() {
        SortKind currentWordsSortKind = this.localStorage.getCurrentWordsSortKind();
        Intrinsics.checkNotNullExpressionValue(currentWordsSortKind, "getCurrentWordsSortKind(...)");
        SortKindItem[] sortKindItemArr = new SortKindItem[4];
        sortKindItemArr[0] = new SortKindItem(SortKind.WORD_AZ, currentWordsSortKind == SortKind.WORD_AZ);
        sortKindItemArr[1] = new SortKindItem(SortKind.WORD_ZA, currentWordsSortKind == SortKind.WORD_ZA);
        sortKindItemArr[2] = new SortKindItem(SortKind.CREATED_DESC, currentWordsSortKind == SortKind.CREATED_DESC);
        sortKindItemArr[3] = new SortKindItem(SortKind.CREATED_ASC, currentWordsSortKind == SortKind.CREATED_ASC);
        this.presenter.presentSortModal(CollectionsKt.listOf((Object[]) sortKindItemArr));
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestSort(SortKind sortKind) {
        Intrinsics.checkNotNullParameter(sortKind, "sortKind");
        this.localStorage.setCurrentWordsSortKind(sortKind);
        fetchItems();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestWordsPractice() {
        if (this.practiceAvailable) {
            ArrayList emptyList = CollectionsKt.emptyList();
            if (this.wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
                List<WordListItem> list = this.wordsItems;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((WordListItem) obj).isAvailableForPractice()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((WordListItem) it.next()).getId()));
                }
                emptyList = arrayList3;
                if (emptyList.isEmpty()) {
                    return;
                }
            }
            this.presenter.presentWordsPractice(this.wordsCollectionKind, emptyList, this.packId, this.difficulty, this.wordsCount);
            return;
        }
        showPaywall();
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

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void requestFeedback(Integer packId, List<Integer> words) {
        this.feedbackRequested = true;
        this.feedbackPackId = packId;
        this.feedbackWords = words;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
    public void sendFiveStarRateResult(int result) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsListInteractor$sendFiveStarRateResult$1(this, result, null), 2, null);
    }
}

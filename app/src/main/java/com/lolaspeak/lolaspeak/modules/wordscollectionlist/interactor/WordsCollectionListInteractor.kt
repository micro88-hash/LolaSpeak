package com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WordsCollectionListInteractor.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u001cX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/interactor/WordsCollectionListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/interactor/WordsCollectionListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/presenter/WordsCollectionListPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/networking/WordsCollectionListNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/presenter/WordsCollectionListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/networking/WordsCollectionListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "initialize", "", "close", "onCreate", "onResume", "requestWordsCollectionItem", "item", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionListInteractor implements WordsCollectionListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WordsCollectionListNetworkingInput networking;
    private final WordsCollectionListPresenterInput presenter;
    private final Source source;
    private final UserInput user;

    /* compiled from: WordsCollectionListInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsCollectionListItem.Type.values().length];
            try {
                iArr[WordsCollectionListItem.Type.NEW_ITEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsCollectionListItem.Type.FAVORITES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsCollectionListItem.Type.USER_PACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsCollectionListInteractor(WordsCollectionListPresenterInput presenter, WordsCollectionListNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.source = source;
        this.user = new User();
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsCollectionListInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
    public void onCreate() {
        WordsCollectionsSourceKind wordsCollectionsSourceKind;
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        if (this.source == Source.WORDS) {
            wordsCollectionsSourceKind = WordsCollectionsSourceKind.WORDS_COLLECTIONS_SECTION;
        } else {
            wordsCollectionsSourceKind = WordsCollectionsSourceKind.FAVORITES;
        }
        mixpanelAnalyticsInput.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(wordsCollectionsSourceKind, true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
    public void onResume() {
        initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
    public void requestWordsCollectionItem(WordsCollectionListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
        if (i == 1) {
            this.presenter.presentWordsCollectionAdd();
            return;
        }
        if (i == 2) {
            if (this.source == Source.WORDS) {
                this.presenter.presentWordsList(WordsCollectionKind.FAVORITES, 0, "", "", "", "", 0);
                return;
            } else {
                this.presenter.presentActivityResult(WordsCollectionKind.FAVORITES, 0);
                close();
                return;
            }
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.source == Source.WORDS) {
            this.presenter.presentWordsList(WordsCollectionKind.USER_PACKS, item.getId(), item.getTitle(), "", item.getEmoji(), "", 0);
        } else {
            this.presenter.presentActivityResult(WordsCollectionKind.USER_PACKS, item.getId());
            close();
        }
    }
}

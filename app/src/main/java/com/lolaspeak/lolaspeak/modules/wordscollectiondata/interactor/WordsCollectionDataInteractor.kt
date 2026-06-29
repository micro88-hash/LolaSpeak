package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor;

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WordsCollectionDataInteractor.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020 X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/interactor/WordsCollectionDataInteractor;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/interactor/WordsCollectionDataInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/presenter/WordsCollectionDataPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/networking/WordsCollectionDataNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "packId", "", "packTitle", "", "packEmoji", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/presenter/WordsCollectionDataPresenterInput;Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/networking/WordsCollectionDataNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;ILjava/lang/String;Ljava/lang/String;)V", "isLoading", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialEmoji", "initialTitle", "initialize", "", "requestClose", "requestWordsUserPackCreateOrUpdate", "title", "emoji", "collectionTitleChanged", "emojiSelected", "requestEmojiPicker", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataInteractor implements WordsCollectionDataInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String initialEmoji;
    private final String initialTitle;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private AtomicBoolean isLoading;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WordsCollectionDataNetworkingInput networking;
    private final String packEmoji;
    private final int packId;
    private final String packTitle;
    private final WordsCollectionDataPresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WordsCollectionDataInteractor(WordsCollectionDataPresenterInput presenter, WordsCollectionDataNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, int i, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.packId = i;
        this.packTitle = packTitle;
        this.packEmoji = packEmoji;
        this.isLoading = new AtomicBoolean(false);
        this.initialEmoji = "😊";
        this.initialTitle = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void initialize() {
        if (this.packId != 0 && this.packTitle.length() > 0 && this.packEmoji.length() > 0) {
            this.mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(true);
            this.presenter.presentEditMode(true);
            this.presenter.presentCollectionEmoji(this.packEmoji);
            this.presenter.presentCollectionTitle(this.packTitle);
            return;
        }
        this.mixpanelAnalytics.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(false);
        this.presenter.presentEditMode(false);
        this.presenter.presentCollectionEmoji(this.initialEmoji);
        this.presenter.presentCollectionTitle(this.initialTitle);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void requestClose() {
        this.mixpanelAnalytics.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING();
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void requestWordsUserPackCreateOrUpdate(String title, String emoji) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (this.isLoading.get()) {
            return;
        }
        this.isLoading.set(true);
        this.presenter.presentSaveButtonLoadingState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WordsCollectionDataInteractor$requestWordsUserPackCreateOrUpdate$1(this, emoji, title, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void collectionTitleChanged(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.presenter.presentSaveButtonEnabledState(StringsKt.trim((CharSequence) title).toString().length() > 0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void emojiSelected(String emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.presenter.presentCollectionEmoji(emoji);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
    public void requestEmojiPicker() {
        this.presenter.presentEmojiPicker();
    }
}

package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor;

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack;
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakPhrasesPacksCategory;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhrasePackListInteractor.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u001eH\u0002J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\u001eH\u0016J\b\u0010.\u001a\u00020\u001eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010/\u001a\u000200X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/interactor/PhrasePackListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/interactor/PhrasePackListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/presenter/PhrasePackListPresenterInput;", "phrasePackListNetworking", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/networking/PhrasePackListNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/presenter/PhrasePackListPresenterInput;Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/networking/PhrasePackListNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "categories", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakPhrasesPacksCategory;", "phrasePacks", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "levelFilter", "", "categoryFilter", "", "Ljava/lang/Integer;", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "onResume", "checkXpChange", "checkNewAchievements", "showPhrasePacks", "requestPhrasePack", "pack", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "showPaywall", "requestContentFilterPicker", "contentFilterKind", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "updateContentFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "removeContentFilters", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListInteractor implements PhrasePackListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<SpeakPhrasesPacksCategory> categories;
    private Integer categoryFilter;
    private Job initializationJob;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private String levelFilter;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final PhrasePackListNetworkingInput phrasePackListNetworking;
    private List<PhrasePack> phrasePacks;
    private final PhrasePackListPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;

    /* compiled from: PhrasePackListInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContentFilterKind.values().length];
            try {
                iArr[ContentFilterKind.LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentFilterKind.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public PhrasePackListInteractor(PhrasePackListPresenterInput presenter, PhrasePackListNetworkingInput phrasePackListNetworking, ProfileNetworkingInput profileNetworking, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(phrasePackListNetworking, "phrasePackListNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.phrasePackListNetworking = phrasePackListNetworking;
        this.profileNetworking = profileNetworking;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.categories = CollectionsKt.emptyList();
        this.phrasePacks = CollectionsKt.emptyList();
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new PhrasePackListInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.SPEAK_PRONUNCIATION_VIEW();
        initialize();
        checkXpChange();
        checkNewAchievements();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PhrasePackListInteractor$checkXpChange$1(this, null), 2, null);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PhrasePackListInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPhrasePacks() {
        int i;
        List<PhrasePack> list = this.phrasePacks;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PhrasePack phrasePack = (PhrasePack) next;
            if (this.levelFilter != null ? Intrinsics.areEqual(phrasePack.getLevel(), this.levelFilter) : true) {
                if (this.categoryFilter != null ? CollectionsKt.contains(phrasePack.getCategories(), this.categoryFilter) : true) {
                    i = 1;
                }
            }
            if (i != 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Object obj : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(new PhrasePackListItem((PhrasePack) obj, i));
            i = i2;
        }
        this.presenter.presentPhrasePacks(arrayList3);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void requestPhrasePack(PhrasePackListItem pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (pack.getAvailable()) {
            this.presenter.presentPhrasePack(pack.getId());
        } else {
            showPaywall();
        }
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

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void requestContentFilterPicker(ContentFilterKind contentFilterKind) {
        Intrinsics.checkNotNullParameter(contentFilterKind, "contentFilterKind");
        List<SpeakPhrasesPacksCategory> list = this.categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SpeakPhrasesPacksCategory speakPhrasesPacksCategory : list) {
            String valueOf = String.valueOf(speakPhrasesPacksCategory.getId());
            String valueOf2 = String.valueOf(speakPhrasesPacksCategory.getId());
            String cover = speakPhrasesPacksCategory.getCover();
            if (cover == null) {
                cover = "";
            }
            arrayList.add(new ContentCategory(valueOf, valueOf2, cover, 0, speakPhrasesPacksCategory.getTitle(), null, 40, null));
        }
        this.presenter.presentContentFilterPicker(new ContentFilterRequest(contentFilterKind, arrayList));
        int i = WhenMappings.$EnumSwitchMapping$0[contentFilterKind.ordinal()];
        if (i == 1) {
            this.mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void updateContentFilter(ContentFilter contentFilter) {
        Integer num;
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        this.presenter.presentContentFilter(contentFilter);
        int i = WhenMappings.$EnumSwitchMapping$0[contentFilter.getKind().ordinal()];
        if (i == 1) {
            String id = contentFilter.getId();
            this.levelFilter = id;
            this.mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(id);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                num = Integer.valueOf(Integer.parseInt(contentFilter.getId()));
            } catch (Exception unused) {
                num = -1;
            }
            this.categoryFilter = num;
            this.mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(num != null ? num.intValue() : 0);
        }
        showPhrasePacks();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void removeContentFilters() {
        this.levelFilter = null;
        this.categoryFilter = null;
        this.mixpanelAnalytics.SPEAK_PRONUNCIATION_FILTER_RESET();
        showPhrasePacks();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
    public void close() {
        this.presenter.close();
    }
}

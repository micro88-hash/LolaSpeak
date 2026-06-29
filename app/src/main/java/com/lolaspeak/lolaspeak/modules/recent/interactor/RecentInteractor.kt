package com.lolaspeak.lolaspeak.modules.recent.interactor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityKind;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind;
import com.lolaspeak.lolaspeak.modules.recent.networking.RecentNetworkingInput;
import com.lolaspeak.lolaspeak.modules.recent.presenter.RecentPresenterInput;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData;
import com.lolaspeak.lolaspeak.networking.model.recent.RecentItem;
import com.lolaspeak.lolaspeak.networking.model.recent.RecentPeriod;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RecentInteractor.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020!X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/interactor/RecentInteractor;", "Lcom/lolaspeak/lolaspeak/modules/recent/interactor/RecentInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/recent/presenter/RecentPresenterInput;", "recentNetworking", "Lcom/lolaspeak/lolaspeak/modules/recent/networking/RecentNetworkingInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/recent/presenter/RecentPresenterInput;Lcom/lolaspeak/lolaspeak/modules/recent/networking/RecentNetworkingInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;)V", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "requestRecentItem", "item", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "openPronunciation", "openTip", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "openEpisodeInfo", "getRecentActivityItems", "", "recentData", "Lcom/lolaspeak/lolaspeak/networking/model/recent/RecentData;", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentInteractor implements RecentInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final RecentPresenterInput presenter;
    private final RecentNetworkingInput recentNetworking;

    /* compiled from: RecentInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecentActivityKind.values().length];
            try {
                iArr[RecentActivityKind.TIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecentActivityKind.WATCH_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecentActivityKind.JOURNEY_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecentActivityKind.INBOX_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecentActivityKind.EPISODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecentActivityKind.SPEAK_PRONUNCIATION_PACK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RecentActivityKind.JOURNEY_PRONUNCIATION_PACK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public RecentInteractor(RecentPresenterInput presenter, RecentNetworkingInput recentNetworking, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, PaywallServiceInput paywallService) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(recentNetworking, "recentNetworking");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.recentNetworking = recentNetworking;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.paywallService = paywallService;
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput
    public void initialize() {
        Job launch$default;
        this.mixpanelAnalytics.RECENT_VIEW();
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new RecentInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput
    public void requestRecentItem(RecentActivityItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getAvailable()) {
            RecentActivityKind kind = item.getKind();
            switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                    openTip(item, TipsSource.TIP);
                    break;
                case 2:
                    openTip(item, TipsSource.WATCH_VIDEO);
                    break;
                case 3:
                    openTip(item, TipsSource.JOURNEY_VIDEO);
                    break;
                case 4:
                    openTip(item, TipsSource.INBOX_VIDEO);
                    break;
                case 5:
                    openEpisodeInfo(item);
                    break;
                case 6:
                    openPronunciation(item);
                    break;
                case 7:
                    openPronunciation(item);
                    break;
            }
            return;
        }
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

    private final void openPronunciation(RecentActivityItem item) {
        this.presenter.presentPronunciation(item.getId());
    }

    private final void openTip(RecentActivityItem item, TipsSource tipsSource) {
        this.presenter.presentTip(item.getId(), tipsSource);
    }

    private final void openEpisodeInfo(RecentActivityItem item) {
        this.presenter.presentEpisodeInfo(item.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecentActivityItem> getRecentActivityItems(RecentData recentData) {
        ArrayList arrayList = new ArrayList();
        for (RecentPeriod recentPeriod : recentData.getData()) {
            arrayList.add(new RecentActivityItem(0, null, 0, null, null, 0, null, true, RecentPeriodKind.INSTANCE.fromDbName(recentPeriod.getType()), false, 639, null));
            for (RecentItem recentItem : recentPeriod.getData()) {
                RecentActivityItem recentActivityItem = new RecentActivityItem(recentItem.getItemId(), null, 0, RecentActivityKind.INSTANCE.fromDbName(recentItem.getKindOfRecent()), null, 0, null, false, null, recentItem.getAvailable(), TypedValues.PositionType.TYPE_DRAWPATH, null);
                RecentActivityKind kind = recentActivityItem.getKind();
                switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                        recentActivityItem.setName(recentItem.getTitle());
                        recentActivityItem.setHeader(recentItem.getSecondaryTitle());
                        recentActivityItem.setImageUrl(recentItem.getCover());
                        break;
                    case 3:
                        recentActivityItem.setName(recentItem.getTitle());
                        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_journey_label);
                        recentActivityItem.setImageUrl(recentItem.getCover());
                        break;
                    case 6:
                        recentActivityItem.setName(recentItem.getTitle());
                        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_speak_label);
                        recentActivityItem.setImageUrl(recentItem.getCover());
                        break;
                    case 7:
                        recentActivityItem.setName(recentItem.getTitle());
                        recentActivityItem.setHeaderResId(R.string.screen_recent_rubric_journey_label);
                        recentActivityItem.setImageUrl(recentItem.getCover());
                        break;
                }
                arrayList.add(recentActivityItem);
            }
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput
    public void close() {
        this.presenter.close();
    }
}

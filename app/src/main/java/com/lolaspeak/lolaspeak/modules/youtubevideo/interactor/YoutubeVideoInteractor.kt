package com.lolaspeak.lolaspeak.modules.youtubevideo.interactor;

import com.lolaspeak.lolaspeak.modules.youtubevideo.presenter.YoutubeVideoPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: YoutubeVideoInteractor.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubevideo/interactor/YoutubeVideoInteractor;", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/interactor/YoutubeVideoInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/presenter/YoutubeVideoPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "videoId", "", "videoCover", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/youtubevideo/presenter/YoutubeVideoPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Ljava/lang/String;Ljava/lang/String;)V", "initialize", "", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeVideoInteractor implements YoutubeVideoInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final YoutubeVideoPresenterInput presenter;
    private final String videoCover;
    private final String videoId;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public YoutubeVideoInteractor(YoutubeVideoPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, String videoId, String videoCover) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.videoId = videoId;
        this.videoCover = videoCover;
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractorInput
    public void initialize() {
        if (this.videoId.length() > 0) {
            this.presenter.presentVideo(this.videoId, this.videoCover);
        } else {
            close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractorInput
    public void close() {
        this.presenter.close();
    }
}

package com.lolaspeak.lolaspeak.modules.reward.interactor;

import androidx.media3.common.MimeTypes;
import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.modules.reward.model.RewardScreenType;
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio;
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: RewardInteractor.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u001cH\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\b\u0010-\u001a\u00020\u001cH\u0016J\b\u0010.\u001a\u00020\u001cH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010/\u001a\u000200X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/interactor/RewardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/reward/interactor/RewardInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/reward/presenter/RewardPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "quality", "", "pronunciationScore", "smoothness", "intonation", "episodesCount", "finishedEpisodesCount", "isOscarMode", "", "improveEpisodesPronunciation", "episodeId", "episodeName", "", "courseTitle", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/reward/presenter/RewardPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IIIIIIZZILjava/lang/String;Ljava/lang/String;Lcom/danikula/videocache/HttpProxyCacheServer;)V", "rewardScreenType", "Lcom/lolaspeak/lolaspeak/modules/reward/model/RewardScreenType;", "notifyProgressAnimationEnd", "", "x", "", "y", "notifyPronunciationProgressAnimationEnd", "requestInitialData", "requestPlayExampleAudio", "audio", "Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "requestStopExampleAudio", "requestPronunciationScoreScreen", "requestUpdatedPronunciationScoreScreen", "requestNewPronunciationScore", "newScore", "openPronunciation", "requestToCloseActivity", "requestToSkipPronunciation", "requestToRepeat", "requestSmoothnessIntonationScreen", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardInteractor implements RewardInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String courseTitle;
    private final int episodeId;
    private final String episodeName;
    private final int episodesCount;
    private final int finishedEpisodesCount;
    private final boolean improveEpisodesPronunciation;
    private final int intonation;
    private final boolean isOscarMode;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final RewardPresenterInput presenter;
    private final int pronunciationScore;
    private final HttpProxyCacheServer proxy;
    private final int quality;
    private RewardScreenType rewardScreenType;
    private final int smoothness;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public RewardInteractor(RewardPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, String episodeName, String courseTitle, HttpProxyCacheServer proxy) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intrinsics.checkNotNullParameter(courseTitle, "courseTitle");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.quality = i;
        this.pronunciationScore = i2;
        this.smoothness = i3;
        this.intonation = i4;
        this.episodesCount = i5;
        this.finishedEpisodesCount = i6;
        this.isOscarMode = z;
        this.improveEpisodesPronunciation = z2;
        this.episodeId = i7;
        this.episodeName = episodeName;
        this.courseTitle = courseTitle;
        this.proxy = proxy;
        this.rewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void notifyProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentTitle(this.quality, this.isOscarMode);
        if (this.isOscarMode) {
            this.presenter.presentDescription(this.quality, this.episodesCount, this.finishedEpisodesCount, x, y);
        } else {
            this.presenter.presentProgressCompletedAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void notifyPronunciationProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestInitialData() {
        this.rewardScreenType = RewardScreenType.CORRECT_WORDS_SCORE;
        boolean z = this.isOscarMode;
        if (z && this.quality >= 80 && this.episodesCount == this.finishedEpisodesCount + 1) {
            this.presenter.presentCongratulationVideo();
            return;
        }
        this.presenter.presentQuality(this.quality, z);
        if (this.isOscarMode) {
            this.presenter.presentOscarProgress(this.episodesCount, this.finishedEpisodesCount);
        } else {
            this.presenter.presentModuleAsPracticeReward();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestPlayExampleAudio(SmoothnessIntonationAudio audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.mixpanelAnalytics.PRONUNCIATION_SCORE_LISTEN_SAMPLE(audio.toString());
        requestStopExampleAudio();
        this.presenter.presentPlayExampleAudio(audio);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestStopExampleAudio() {
        this.presenter.presentStopExampleAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestPronunciationScoreScreen() {
        requestStopExampleAudio();
        if (!this.improveEpisodesPronunciation) {
            requestToCloseActivity();
            return;
        }
        this.rewardScreenType = RewardScreenType.INITIAL_PRONUNCIATION_SCORE;
        this.mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW(this.courseTitle, this.episodeName, this.pronunciationScore);
        this.presenter.presentPronunciationScoreScreen();
        BuildersKt.launch(this, null, null, new RewardInteractor$requestPronunciationScoreScreen$1(this, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestUpdatedPronunciationScoreScreen() {
        this.rewardScreenType = RewardScreenType.UPDATED_PRONUNCIATION_SCORE;
        this.presenter.presentUpdatedPronunciationScoreScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestNewPronunciationScore(int newScore) {
        BuildersKt.launch(this, null, null, new RewardInteractor$requestNewPronunciationScore$1(this, newScore, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void openPronunciation() {
        this.presenter.stopProgressAudio();
        this.presenter.presentPronunciation(this.episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestToCloseActivity() {
        if (this.rewardScreenType == RewardScreenType.INITIAL_PRONUNCIATION_SCORE) {
            this.mixpanelAnalytics.PRONUNCIATION_SCORE_CLOSE(this.episodeName);
        }
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestToSkipPronunciation() {
        this.mixpanelAnalytics.PRONUNCIATION_SCORE_SKIP(this.episodeName);
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestToRepeat() {
        this.presenter.presentTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
    public void requestSmoothnessIntonationScreen() {
        this.presenter.stopProgressAudio();
        if (this.isOscarMode) {
            requestToCloseActivity();
            return;
        }
        this.rewardScreenType = RewardScreenType.FLUENCY_INTONATION_SCORE;
        this.mixpanelAnalytics.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(this.courseTitle, this.episodeName, this.intonation, this.smoothness);
        this.presenter.presentSmoothnessIntonationScreen(this.smoothness, this.intonation);
    }
}

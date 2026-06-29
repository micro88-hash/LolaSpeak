package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor;

import com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworkingInput;
import com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EpisodeInfoInteractor.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0002J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020(X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/interactor/EpisodeInfoInteractor;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/interactor/EpisodeInfoInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/presenter/EpisodeInfoPresenterInput;", "episodeInfoNetworking", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/networking/EpisodeInfoNetworkingInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/episodeinfo/presenter/EpisodeInfoPresenterInput;Lcom/lolaspeak/lolaspeak/modules/episodeinfo/networking/EpisodeInfoNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;ILcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "initializationJob", "Lkotlinx/coroutines/Job;", "onResume", "", "initialize", "requestCloseActivity", "onPracticeRequested", "onOscarRequested", "onTipsRequested", "onPronunciationRequested", "onRecordingRequested", "checkXpChange", "checkNewAchievements", "checkUserFeedbackNeeded", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoInteractor implements EpisodeInfoInteractorInput, CoroutineScope {
    public static final String TAG = "EpisodeInfoInteractor";
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private EpisodeInfoData episode;
    private final int episodeId;
    private final EpisodeInfoNetworkingInput episodeInfoNetworking;
    private Job initializationJob;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final EpisodeInfoPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private Source source;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public EpisodeInfoInteractor(EpisodeInfoPresenterInput presenter, EpisodeInfoNetworkingInput episodeInfoNetworking, ProfileNetworkingInput profileNetworking, LeaderboardMyXpServiceInput leaderboardMyXpService, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, int i, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(episodeInfoNetworking, "episodeInfoNetworking");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.episodeInfoNetworking = episodeInfoNetworking;
        this.profileNetworking = profileNetworking;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.episodeId = i;
        this.source = source;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onResume() {
        initialize();
        checkXpChange();
        checkNewAchievements();
        checkUserFeedbackNeeded();
    }

    private final void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new EpisodeInfoInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void requestCloseActivity() {
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onPracticeRequested() {
        Source source;
        EpisodeInfoPresenterInput episodeInfoPresenterInput = this.presenter;
        EpisodeInfoData episodeInfoData = this.episode;
        Intrinsics.checkNotNull(episodeInfoData);
        int id = episodeInfoData.getId();
        if (this.source == Source.FEED_NEXT_EPISODE_BUTTON) {
            source = Source.FEED_NEXT_EPISODE_BUTTON;
        } else {
            source = Source.EPISODE_INFO;
        }
        episodeInfoPresenterInput.presentPractice(id, source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onOscarRequested() {
        EpisodeInfoData episodeInfoData = this.episode;
        if (episodeInfoData != null) {
            this.presenter.presentOscar(episodeInfoData.getId());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onTipsRequested() {
        EpisodeInfoData episodeInfoData = this.episode;
        if (episodeInfoData != null) {
            this.presenter.presentTips(episodeInfoData.getId());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onPronunciationRequested() {
        EpisodeInfoData episodeInfoData = this.episode;
        if (episodeInfoData != null) {
            this.presenter.presentPronunciation(episodeInfoData.getId());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
    public void onRecordingRequested() {
        EpisodeInfoData episodeInfoData = this.episode;
        if (episodeInfoData != null) {
            this.presenter.presentReview(episodeInfoData);
        }
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new EpisodeInfoInteractor$checkXpChange$1(this, null), 2, null);
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new EpisodeInfoInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    private final void checkUserFeedbackNeeded() {
        if (this.episode != null) {
            LocalStorageInput localStorageInput = this.localStorage;
            String id = this.user.getId();
            EpisodeInfoData episodeInfoData = this.episode;
            Intrinsics.checkNotNull(episodeInfoData);
            if (localStorageInput.getCourseUserFeedbackShown(id, String.valueOf(episodeInfoData.getCourseId()))) {
                return;
            }
            BuildersKt.launch(this, Dispatchers.getIO(), null, new EpisodeInfoInteractor$checkUserFeedbackNeeded$1(this, null), 2, null);
        }
    }
}

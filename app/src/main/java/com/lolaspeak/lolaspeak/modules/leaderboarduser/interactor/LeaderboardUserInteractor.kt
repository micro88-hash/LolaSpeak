package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor;

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LeaderboardUserInteractor.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\u000e\u0010\u001b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/interactor/LeaderboardUserInteractor;", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/interactor/LeaderboardUserInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/presenter/LeaderboardUserPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "isEditMode", "", "avatarUrl", "", "username", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/presenter/LeaderboardUserPresenterInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;ZLjava/lang/String;Ljava/lang/String;)V", "avatarChanged", "usernameChanged", "initialize", "", "requestToClose", "requestGenerateScreen", "requestInvitationScreen", "requestCompetitionStart", "requestSaveChanges", "saveChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestGenerateAvatar", "requestGenerateUsername", "trackLeaderboardJoinCloseEvent", "trackLeaderboardUserInfoCloseEvent", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardUserInteractor implements LeaderboardUserInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private boolean avatarChanged;
    private String avatarUrl;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isEditMode;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final LeaderboardNetworkingInput networking;
    private final LeaderboardUserPresenterInput presenter;
    private String username;
    private boolean usernameChanged;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public LeaderboardUserInteractor(LeaderboardUserPresenterInput presenter, LeaderboardNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, boolean z, String avatarUrl, String username) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(username, "username");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.isEditMode = z;
        this.avatarUrl = avatarUrl;
        this.username = username;
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void initialize() {
        if (this.isEditMode) {
            this.mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW();
            this.presenter.presentEditMode();
            this.presenter.presentAvatar(this.avatarUrl);
            this.presenter.presentUsername(this.username);
            return;
        }
        this.presenter.presentOnboardingMode();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardUserInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestToClose() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestGenerateScreen() {
        this.mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW();
        this.presenter.presentGenerateScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestInvitationScreen() {
        this.presenter.presentInvitationScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestCompetitionStart() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardUserInteractor$requestCompetitionStart$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestSaveChanges() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardUserInteractor$requestSaveChanges$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveChanges(Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new LeaderboardUserInteractor$saveChanges$2(this, null), continuation);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestGenerateAvatar() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardUserInteractor$requestGenerateAvatar$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void requestGenerateUsername() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LeaderboardUserInteractor$requestGenerateUsername$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void trackLeaderboardJoinCloseEvent() {
        this.mixpanelAnalytics.LEADERBOARD_JOIN_CLOSE();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
    public void trackLeaderboardUserInfoCloseEvent() {
        this.mixpanelAnalytics.LEADERBOARD_USER_INFO_CLOSE();
    }
}

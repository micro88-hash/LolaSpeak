package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter;

import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUserPresenter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/presenter/LeaderboardUserPresenter;", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/presenter/LeaderboardUserPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/activity/LeaderboardUserActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentOnboardingMode", "presentEditMode", "presentGenerateScreen", "presentInvitationScreen", "presentLeaderboardScreen", "presentAvatar", "avatarUrl", "", "presentUsername", "username", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardUserPresenter implements LeaderboardUserPresenterInput {
    private final WeakReference<LeaderboardUserActivityInput> activity;

    public LeaderboardUserPresenter(WeakReference<LeaderboardUserActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void close() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentOnboardingMode() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayOnboardingMode();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentEditMode() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayEditMode();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentGenerateScreen() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayGenerateScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentInvitationScreen() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayInvitationScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentLeaderboardScreen() {
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayLeaderboardScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentAvatar(String avatarUrl) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayAvatar(avatarUrl);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
    public void presentUsername(String username) {
        Intrinsics.checkNotNullParameter(username, "username");
        LeaderboardUserActivityInput leaderboardUserActivityInput = this.activity.get();
        if (leaderboardUserActivityInput != null) {
            leaderboardUserActivityInput.displayUsername(username);
        }
    }
}

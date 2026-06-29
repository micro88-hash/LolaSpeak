package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter;

import io.sentry.protocol.User;
import kotlin.Metadata;

/* compiled from: LeaderboardUserPresenterInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/presenter/LeaderboardUserPresenterInput;", "", "close", "", "presentOnboardingMode", "presentEditMode", "presentGenerateScreen", "presentInvitationScreen", "presentLeaderboardScreen", "presentAvatar", "avatarUrl", "", "presentUsername", "username", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LeaderboardUserPresenterInput {
    void close();

    void presentAvatar(String avatarUrl);

    void presentEditMode();

    void presentGenerateScreen();

    void presentInvitationScreen();

    void presentLeaderboardScreen();

    void presentOnboardingMode();

    void presentUsername(String username);
}

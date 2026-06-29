package com.lolaspeak.lolaspeak.modules.leaderboard.presenter;

import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LeaderboardPresenterInput.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J,\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/presenter/LeaderboardPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentLeaderboard", "end_timestamp", "", "leagues", "", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardLeagueItem;", "users", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LeaderboardPresenterInput {
    void close();

    void presentLeaderboard(long endTimestamp, List<LeaderboardLeagueItem> leagues, List<LeaderboardUserItem> users);

    void presentLoaderState(boolean visible);
}

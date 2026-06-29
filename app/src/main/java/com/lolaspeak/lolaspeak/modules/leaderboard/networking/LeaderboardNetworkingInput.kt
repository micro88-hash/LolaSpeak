package com.lolaspeak.lolaspeak.modules.leaderboard.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: LeaderboardNetworkingInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "", "getLeaderboard", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLeaderboardMyXp", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpResponse;", "generateLeaderboardAvatar", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardAvatarResponse;", "generateLeaderboardUsername", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUsernameResponse;", "saveLeaderboardAvatar", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "avatarUrl", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLeaderboardUsername", "username", "startLeaderboardCompetition", "checkLeaderboardResult", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultResponse;", "notifyLeaderboardResultSeen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LeaderboardNetworkingInput {
    Object checkLeaderboardResult(Continuation<? super LeaderboardResultResponse> continuation);

    Object generateLeaderboardAvatar(Continuation<? super LeaderboardAvatarResponse> continuation);

    Object generateLeaderboardUsername(Continuation<? super LeaderboardUsernameResponse> continuation);

    Object getLeaderboard(Continuation<? super LeaderboardResponse> continuation);

    Object getLeaderboardMyXp(Continuation<? super LeaderboardMyXpResponse> continuation);

    Object notifyLeaderboardResultSeen(Continuation<? super OkResponse> continuation);

    Object saveLeaderboardAvatar(String str, Continuation<? super OkResponse> continuation);

    Object saveLeaderboardUsername(String str, Continuation<? super OkResponse> continuation);

    Object startLeaderboardCompetition(Continuation<? super OkResponse> continuation);
}

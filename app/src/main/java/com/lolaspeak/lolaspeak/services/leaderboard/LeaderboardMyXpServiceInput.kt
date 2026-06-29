package com.lolaspeak.lolaspeak.services.leaderboard;

import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: LeaderboardMyXpServiceInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "", "myXpData", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "getMyXpData", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "setMyXpData", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;)V", "checkXpChange", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LeaderboardMyXpServiceInput {
    Object checkXpChange(Continuation<? super Unit> continuation);

    LeaderboardMyXpData getMyXpData();

    void setMyXpData(LeaderboardMyXpData leaderboardMyXpData);
}

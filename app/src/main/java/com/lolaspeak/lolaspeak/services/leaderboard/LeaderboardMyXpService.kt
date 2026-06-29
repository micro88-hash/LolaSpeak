package com.lolaspeak.lolaspeak.services.leaderboard;

import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardMyXpService.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpService;", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;)V", "value", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "myXpData", "getMyXpData", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "setMyXpData", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;)V", "checkXpChange", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardMyXpService implements LeaderboardMyXpServiceInput {
    private static LeaderboardMyXpData myXpData;
    private final WeakReference<LocalizedActivity> activity;
    private final LeaderboardNetworkingInput leaderboardNetworking;

    public LeaderboardMyXpService(WeakReference<LocalizedActivity> activity, LeaderboardNetworkingInput leaderboardNetworking) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        this.activity = activity;
        this.leaderboardNetworking = leaderboardNetworking;
    }

    @Override // com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
    public LeaderboardMyXpData getMyXpData() {
        return myXpData;
    }

    @Override // com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
    public void setMyXpData(LeaderboardMyXpData leaderboardMyXpData) {
        myXpData = leaderboardMyXpData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0056, code lost:
    
        if (r13 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object checkXpChange(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1
            if (r0 == 0) goto L14
            r0 = r13
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1 r0 = (com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1 r0 = new com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1
            r0.<init>(r12, r13)
        L19:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L47
            if (r2 != r3) goto L3f
            int r1 = r0.I$1
            int r1 = r0.I$0
            java.lang.Object r1 = r0.L$2
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            java.lang.Object r2 = r0.L$1
            com.lolaspeak.lolaspeak.components.LocalizedActivity r2 = (com.lolaspeak.lolaspeak.components.LocalizedActivity) r2
            java.lang.Object r0 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse r0 = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r0
            kotlin.ResultKt.throwOnFailure(r13)
            r6 = r12
            goto Lc6
        L3f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L47:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L59
        L4b:
            kotlin.ResultKt.throwOnFailure(r13)
            com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput r13 = r12.leaderboardNetworking
            r0.label = r4
            java.lang.Object r13 = r13.getLeaderboardMyXp(r0)
            if (r13 != r1) goto L59
            goto Lc3
        L59:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse r13 = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r13
            java.lang.ref.WeakReference<com.lolaspeak.lolaspeak.components.LocalizedActivity> r2 = r12.activity
            java.lang.Object r2 = r2.get()
            r9 = r2
            com.lolaspeak.lolaspeak.components.LocalizedActivity r9 = (com.lolaspeak.lolaspeak.components.LocalizedActivity) r9
            if (r9 == 0) goto Ldb
            if (r13 == 0) goto Ldb
            boolean r2 = r13.getAssigned()
            if (r2 != r4) goto Ldb
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r13.getData()
            if (r2 == 0) goto Ldb
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r12.getMyXpData()
            if (r2 == 0) goto Lc9
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r13.getData()
            int r2 = r2.getUserXp()
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r4 = r12.getMyXpData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.getUserXp()
            int r10 = r2 - r4
            if (r10 <= 0) goto Lc9
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r2 = r13.getData()
            int r8 = r2.getUserPosition()
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$2 r5 = new com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$2
            r11 = 0
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r0.L$0 = r13
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r12
            r0.L$2 = r7
            r0.I$0 = r10
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
            if (r12 != r1) goto Lc4
        Lc3:
            return r1
        Lc4:
            r0 = r13
            r1 = r7
        Lc6:
            r13 = r0
            r7 = r1
            goto Lca
        Lc9:
            r6 = r12
        Lca:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r12 = r6.getMyXpData()
            if (r12 == 0) goto Ld4
            boolean r12 = r7.element
            if (r12 == 0) goto Ldb
        Ld4:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r12 = r13.getData()
            r6.setMyXpData(r12)
        Ldb:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService.checkXpChange(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

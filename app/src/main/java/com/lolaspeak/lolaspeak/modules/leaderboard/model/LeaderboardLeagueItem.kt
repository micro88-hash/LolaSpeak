package com.lolaspeak.lolaspeak.modules.leaderboard.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardLeagueItem.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardLeagueItem;", "", "name", "", "image", "current", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;)V", "getName", "()Ljava/lang/String;", "getImage", "getCurrent", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardLeagueItem {
    private final boolean current;
    private final String image;
    private final String name;

    public static /* synthetic */ LeaderboardLeagueItem copy$default(LeaderboardLeagueItem leaderboardLeagueItem, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = leaderboardLeagueItem.name;
        }
        if ((i & 2) != 0) {
            str2 = leaderboardLeagueItem.image;
        }
        if ((i & 4) != 0) {
            z = leaderboardLeagueItem.current;
        }
        return leaderboardLeagueItem.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCurrent() {
        return this.current;
    }

    public final LeaderboardLeagueItem copy(String name, String image, boolean current) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        return new LeaderboardLeagueItem(name, image, current);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardLeagueItem)) {
            return false;
        }
        LeaderboardLeagueItem leaderboardLeagueItem = (LeaderboardLeagueItem) other;
        return Intrinsics.areEqual(this.name, leaderboardLeagueItem.name) && Intrinsics.areEqual(this.image, leaderboardLeagueItem.image) && this.current == leaderboardLeagueItem.current;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.current);
    }

    public String toString() {
        return "LeaderboardLeagueItem(name=" + this.name + ", image=" + this.image + ", current=" + this.current + ")";
    }

    public LeaderboardLeagueItem(String name, String image, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        this.name = name;
        this.image = image;
        this.current = z;
    }

    public final String getName() {
        return this.name;
    }

    public final String getImage() {
        return this.image;
    }

    public final boolean getCurrent() {
        return this.current;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LeaderboardLeagueItem(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r3) {
        /*
            r2 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r3.getName()
            java.lang.String r1 = r3.getImage()
            if (r1 != 0) goto L11
            java.lang.String r1 = ""
        L11:
            boolean r3 = r3.getCurrent()
            r2.<init>(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem.<init>(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague):void");
    }
}

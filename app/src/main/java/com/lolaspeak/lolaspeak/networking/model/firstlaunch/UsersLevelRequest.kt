package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UsersLevelRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/UsersLevelRequest;", "", "level", "", "<init>", "(Ljava/lang/String;)V", "getLevel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersLevelRequest {
    private final String level;

    public static /* synthetic */ UsersLevelRequest copy$default(UsersLevelRequest usersLevelRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usersLevelRequest.level;
        }
        return usersLevelRequest.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    public final UsersLevelRequest copy(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new UsersLevelRequest(level);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UsersLevelRequest) && Intrinsics.areEqual(this.level, ((UsersLevelRequest) other).level);
    }

    public int hashCode() {
        return this.level.hashCode();
    }

    public String toString() {
        return "UsersLevelRequest(level=" + this.level + ")";
    }

    public UsersLevelRequest(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
    }

    public final String getLevel() {
        return this.level;
    }
}

package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyUpdates.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUpdates;", "", "modified", "", "current", "", "next", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getModified", "()Z", "getCurrent", "()Ljava/lang/String;", "getNext", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyUpdates {
    private final String current;
    private final boolean modified;
    private final String next;

    public static /* synthetic */ JourneyUpdates copy$default(JourneyUpdates journeyUpdates, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = journeyUpdates.modified;
        }
        if ((i & 2) != 0) {
            str = journeyUpdates.current;
        }
        if ((i & 4) != 0) {
            str2 = journeyUpdates.next;
        }
        return journeyUpdates.copy(z, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getModified() {
        return this.modified;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurrent() {
        return this.current;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    public final JourneyUpdates copy(boolean modified, String current, String next) {
        return new JourneyUpdates(modified, current, next);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyUpdates)) {
            return false;
        }
        JourneyUpdates journeyUpdates = (JourneyUpdates) other;
        return this.modified == journeyUpdates.modified && Intrinsics.areEqual(this.current, journeyUpdates.current) && Intrinsics.areEqual(this.next, journeyUpdates.next);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.modified) * 31;
        String str = this.current;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.next;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "JourneyUpdates(modified=" + this.modified + ", current=" + this.current + ", next=" + this.next + ")";
    }

    public JourneyUpdates(boolean z, String str, String str2) {
        this.modified = z;
        this.current = str;
        this.next = str2;
    }

    public final boolean getModified() {
        return this.modified;
    }

    public final String getCurrent() {
        return this.current;
    }

    public final String getNext() {
        return this.next;
    }
}

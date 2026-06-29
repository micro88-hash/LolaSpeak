package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/NotificationRequest;", "", "notificationEnabled", "", "notificationTime", "", "<init>", "(ZLjava/lang/String;)V", "getNotificationEnabled", "()Z", "getNotificationTime", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NotificationRequest {

    @SerializedName("notification_enabled")
    private final boolean notificationEnabled;

    @SerializedName("notification_time")
    private final String notificationTime;

    public static /* synthetic */ NotificationRequest copy$default(NotificationRequest notificationRequest, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationRequest.notificationEnabled;
        }
        if ((i & 2) != 0) {
            str = notificationRequest.notificationTime;
        }
        return notificationRequest.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNotificationTime() {
        return this.notificationTime;
    }

    public final NotificationRequest copy(boolean notificationEnabled, String notificationTime) {
        Intrinsics.checkNotNullParameter(notificationTime, "notificationTime");
        return new NotificationRequest(notificationEnabled, notificationTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationRequest)) {
            return false;
        }
        NotificationRequest notificationRequest = (NotificationRequest) other;
        return this.notificationEnabled == notificationRequest.notificationEnabled && Intrinsics.areEqual(this.notificationTime, notificationRequest.notificationTime);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.notificationEnabled) * 31) + this.notificationTime.hashCode();
    }

    public String toString() {
        return "NotificationRequest(notificationEnabled=" + this.notificationEnabled + ", notificationTime=" + this.notificationTime + ")";
    }

    public NotificationRequest(boolean z, String notificationTime) {
        Intrinsics.checkNotNullParameter(notificationTime, "notificationTime");
        this.notificationEnabled = z;
        this.notificationTime = notificationTime;
    }

    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    public final String getNotificationTime() {
        return this.notificationTime;
    }
}

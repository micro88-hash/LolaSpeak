package com.lolaspeak.lolaspeak.networking.model.notifications;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationInfo.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/notifications/NotificationInfo;", "", "itemId", "", "title", "", "type", "notificationTime", "notificationEnabled", "", "numberOfFreezes", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/util/List;)V", "getItemId", "()I", "getTitle", "()Ljava/lang/String;", "getType", "getNotificationTime", "getNotificationEnabled", "()Z", "getNumberOfFreezes", "getStreaks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NotificationInfo {

    @SerializedName("id")
    private final int itemId;

    @SerializedName("notification_enabled")
    private final boolean notificationEnabled;

    @SerializedName("notification_time")
    private final String notificationTime;

    @SerializedName("number_of_freezes")
    private final int numberOfFreezes;
    private final List<StreakData> streaks;
    private final String title;
    private final String type;

    public static /* synthetic */ NotificationInfo copy$default(NotificationInfo notificationInfo, int i, String str, String str2, String str3, boolean z, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = notificationInfo.itemId;
        }
        if ((i3 & 2) != 0) {
            str = notificationInfo.title;
        }
        if ((i3 & 4) != 0) {
            str2 = notificationInfo.type;
        }
        if ((i3 & 8) != 0) {
            str3 = notificationInfo.notificationTime;
        }
        if ((i3 & 16) != 0) {
            z = notificationInfo.notificationEnabled;
        }
        if ((i3 & 32) != 0) {
            i2 = notificationInfo.numberOfFreezes;
        }
        if ((i3 & 64) != 0) {
            list = notificationInfo.streaks;
        }
        int i4 = i2;
        List list2 = list;
        boolean z2 = z;
        String str4 = str2;
        return notificationInfo.copy(i, str, str4, str3, z2, i4, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final String getNotificationTime() {
        return this.notificationTime;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    /* renamed from: component6, reason: from getter */
    public final int getNumberOfFreezes() {
        return this.numberOfFreezes;
    }

    public final List<StreakData> component7() {
        return this.streaks;
    }

    public final NotificationInfo copy(int itemId, String title, String type, String notificationTime, boolean notificationEnabled, int numberOfFreezes, List<StreakData> streaks) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        return new NotificationInfo(itemId, title, type, notificationTime, notificationEnabled, numberOfFreezes, streaks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationInfo)) {
            return false;
        }
        NotificationInfo notificationInfo = (NotificationInfo) other;
        return this.itemId == notificationInfo.itemId && Intrinsics.areEqual(this.title, notificationInfo.title) && Intrinsics.areEqual(this.type, notificationInfo.type) && Intrinsics.areEqual(this.notificationTime, notificationInfo.notificationTime) && this.notificationEnabled == notificationInfo.notificationEnabled && this.numberOfFreezes == notificationInfo.numberOfFreezes && Intrinsics.areEqual(this.streaks, notificationInfo.streaks);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.itemId) * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.notificationTime;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + Integer.hashCode(this.numberOfFreezes)) * 31) + this.streaks.hashCode();
    }

    public String toString() {
        return "NotificationInfo(itemId=" + this.itemId + ", title=" + this.title + ", type=" + this.type + ", notificationTime=" + this.notificationTime + ", notificationEnabled=" + this.notificationEnabled + ", numberOfFreezes=" + this.numberOfFreezes + ", streaks=" + this.streaks + ")";
    }

    public NotificationInfo(int i, String title, String type, String str, boolean z, int i2, List<StreakData> streaks) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        this.itemId = i;
        this.title = title;
        this.type = type;
        this.notificationTime = str;
        this.notificationEnabled = z;
        this.numberOfFreezes = i2;
        this.streaks = streaks;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getNotificationTime() {
        return this.notificationTime;
    }

    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    public final int getNumberOfFreezes() {
        return this.numberOfFreezes;
    }

    public final List<StreakData> getStreaks() {
        return this.streaks;
    }
}

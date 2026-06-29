package com.lolaspeak.lolaspeak.networking.model.watchvideo;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchVideoProgressRequestData.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;", "", "videoId", "", "completed", "", "source", "", "journeyUnitId", "<init>", "(IZLjava/lang/String;Ljava/lang/Integer;)V", "getVideoId", "()I", "getCompleted", "()Z", "getSource", "()Ljava/lang/String;", "getJourneyUnitId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(IZLjava/lang/String;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchVideoProgressRequestData {
    private final boolean completed;

    @SerializedName("journey_unit")
    private final Integer journeyUnitId;
    private final String source;

    @SerializedName("watch_video")
    private final int videoId;

    public static /* synthetic */ WatchVideoProgressRequestData copy$default(WatchVideoProgressRequestData watchVideoProgressRequestData, int i, boolean z, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = watchVideoProgressRequestData.videoId;
        }
        if ((i2 & 2) != 0) {
            z = watchVideoProgressRequestData.completed;
        }
        if ((i2 & 4) != 0) {
            str = watchVideoProgressRequestData.source;
        }
        if ((i2 & 8) != 0) {
            num = watchVideoProgressRequestData.journeyUnitId;
        }
        return watchVideoProgressRequestData.copy(i, z, str, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVideoId() {
        return this.videoId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }

    public final WatchVideoProgressRequestData copy(int videoId, boolean completed, String source, Integer journeyUnitId) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new WatchVideoProgressRequestData(videoId, completed, source, journeyUnitId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchVideoProgressRequestData)) {
            return false;
        }
        WatchVideoProgressRequestData watchVideoProgressRequestData = (WatchVideoProgressRequestData) other;
        return this.videoId == watchVideoProgressRequestData.videoId && this.completed == watchVideoProgressRequestData.completed && Intrinsics.areEqual(this.source, watchVideoProgressRequestData.source) && Intrinsics.areEqual(this.journeyUnitId, watchVideoProgressRequestData.journeyUnitId);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.videoId) * 31) + Boolean.hashCode(this.completed)) * 31) + this.source.hashCode()) * 31;
        Integer num = this.journeyUnitId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "WatchVideoProgressRequestData(videoId=" + this.videoId + ", completed=" + this.completed + ", source=" + this.source + ", journeyUnitId=" + this.journeyUnitId + ")";
    }

    public WatchVideoProgressRequestData(int i, boolean z, String source, Integer num) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.videoId = i;
        this.completed = z;
        this.source = source;
        this.journeyUnitId = num;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }
}

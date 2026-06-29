package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Struggle.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Struggle;", "", "id", "", "title", "", "image", "watchVideo", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getImage", "getWatchVideo", "()Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Struggle {
    private final int id;
    private final String image;
    private final String title;

    @SerializedName("watch_video")
    private final TipData watchVideo;

    public static /* synthetic */ Struggle copy$default(Struggle struggle, int i, String str, String str2, TipData tipData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = struggle.id;
        }
        if ((i2 & 2) != 0) {
            str = struggle.title;
        }
        if ((i2 & 4) != 0) {
            str2 = struggle.image;
        }
        if ((i2 & 8) != 0) {
            tipData = struggle.watchVideo;
        }
        return struggle.copy(i, str, str2, tipData);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final TipData getWatchVideo() {
        return this.watchVideo;
    }

    public final Struggle copy(int id, String title, String image, TipData watchVideo) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(watchVideo, "watchVideo");
        return new Struggle(id, title, image, watchVideo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Struggle)) {
            return false;
        }
        Struggle struggle = (Struggle) other;
        return this.id == struggle.id && Intrinsics.areEqual(this.title, struggle.title) && Intrinsics.areEqual(this.image, struggle.image) && Intrinsics.areEqual(this.watchVideo, struggle.watchVideo);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.image;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.watchVideo.hashCode();
    }

    public String toString() {
        return "Struggle(id=" + this.id + ", title=" + this.title + ", image=" + this.image + ", watchVideo=" + this.watchVideo + ")";
    }

    public Struggle(int i, String title, String str, TipData watchVideo) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(watchVideo, "watchVideo");
        this.id = i;
        this.title = title;
        this.image = str;
        this.watchVideo = watchVideo;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getImage() {
        return this.image;
    }

    public final TipData getWatchVideo() {
        return this.watchVideo;
    }
}

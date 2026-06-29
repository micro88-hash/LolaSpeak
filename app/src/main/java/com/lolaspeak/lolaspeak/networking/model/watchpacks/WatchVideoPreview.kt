package com.lolaspeak.lolaspeak.networking.model.watchpacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchVideoPreview.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchVideoPreview;", "", "id", "", "name", "", "coverImage", "duration", "", "status", "available", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;FLjava/lang/String;Z)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCoverImage", "getDuration", "()F", "getStatus", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchVideoPreview {
    private final boolean available;

    @SerializedName("cover_image")
    private final String coverImage;
    private final float duration;
    private final int id;
    private final String name;
    private final String status;

    public static /* synthetic */ WatchVideoPreview copy$default(WatchVideoPreview watchVideoPreview, int i, String str, String str2, float f, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = watchVideoPreview.id;
        }
        if ((i2 & 2) != 0) {
            str = watchVideoPreview.name;
        }
        if ((i2 & 4) != 0) {
            str2 = watchVideoPreview.coverImage;
        }
        if ((i2 & 8) != 0) {
            f = watchVideoPreview.duration;
        }
        if ((i2 & 16) != 0) {
            str3 = watchVideoPreview.status;
        }
        if ((i2 & 32) != 0) {
            z = watchVideoPreview.available;
        }
        String str4 = str3;
        boolean z2 = z;
        return watchVideoPreview.copy(i, str, str2, f, str4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component4, reason: from getter */
    public final float getDuration() {
        return this.duration;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final WatchVideoPreview copy(int id, String name, String coverImage, float duration, String status, boolean available) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        return new WatchVideoPreview(id, name, coverImage, duration, status, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchVideoPreview)) {
            return false;
        }
        WatchVideoPreview watchVideoPreview = (WatchVideoPreview) other;
        return this.id == watchVideoPreview.id && Intrinsics.areEqual(this.name, watchVideoPreview.name) && Intrinsics.areEqual(this.coverImage, watchVideoPreview.coverImage) && Float.compare(this.duration, watchVideoPreview.duration) == 0 && Intrinsics.areEqual(this.status, watchVideoPreview.status) && this.available == watchVideoPreview.available;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.coverImage;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.duration)) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "WatchVideoPreview(id=" + this.id + ", name=" + this.name + ", coverImage=" + this.coverImage + ", duration=" + this.duration + ", status=" + this.status + ", available=" + this.available + ")";
    }

    public WatchVideoPreview(int i, String name, String str, float f, String status, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = i;
        this.name = name;
        this.coverImage = str;
        this.duration = f;
        this.status = status;
        this.available = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final float getDuration() {
        return this.duration;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}

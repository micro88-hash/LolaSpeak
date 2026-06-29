package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationModelSettings.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationModelSettings;", "", "version", "", "key", "", "downloadUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getVersion", "()I", "getKey", "()Ljava/lang/String;", "getDownloadUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationModelSettings {
    private final String downloadUrl;
    private final String key;
    private final int version;

    public PronunciationModelSettings() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ PronunciationModelSettings copy$default(PronunciationModelSettings pronunciationModelSettings, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pronunciationModelSettings.version;
        }
        if ((i2 & 2) != 0) {
            str = pronunciationModelSettings.key;
        }
        if ((i2 & 4) != 0) {
            str2 = pronunciationModelSettings.downloadUrl;
        }
        return pronunciationModelSettings.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final PronunciationModelSettings copy(int version, String key, String downloadUrl) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        return new PronunciationModelSettings(version, key, downloadUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationModelSettings)) {
            return false;
        }
        PronunciationModelSettings pronunciationModelSettings = (PronunciationModelSettings) other;
        return this.version == pronunciationModelSettings.version && Intrinsics.areEqual(this.key, pronunciationModelSettings.key) && Intrinsics.areEqual(this.downloadUrl, pronunciationModelSettings.downloadUrl);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.version) * 31) + this.key.hashCode()) * 31) + this.downloadUrl.hashCode();
    }

    public String toString() {
        return "PronunciationModelSettings(version=" + this.version + ", key=" + this.key + ", downloadUrl=" + this.downloadUrl + ")";
    }

    public PronunciationModelSettings(int i, String key, String downloadUrl) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        this.version = i;
        this.key = key;
        this.downloadUrl = downloadUrl;
    }

    public /* synthetic */ PronunciationModelSettings(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2);
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }
}

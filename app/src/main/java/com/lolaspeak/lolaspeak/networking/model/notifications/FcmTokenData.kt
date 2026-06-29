package com.lolaspeak.lolaspeak.networking.model.notifications;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FcmTokenData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/notifications/FcmTokenData;", "", "token", "", "device", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getDevice", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FcmTokenData {
    private final String device;
    private final String token;

    public static /* synthetic */ FcmTokenData copy$default(FcmTokenData fcmTokenData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fcmTokenData.token;
        }
        if ((i & 2) != 0) {
            str2 = fcmTokenData.device;
        }
        return fcmTokenData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDevice() {
        return this.device;
    }

    public final FcmTokenData copy(String token, String device) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(device, "device");
        return new FcmTokenData(token, device);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FcmTokenData)) {
            return false;
        }
        FcmTokenData fcmTokenData = (FcmTokenData) other;
        return Intrinsics.areEqual(this.token, fcmTokenData.token) && Intrinsics.areEqual(this.device, fcmTokenData.device);
    }

    public int hashCode() {
        return (this.token.hashCode() * 31) + this.device.hashCode();
    }

    public String toString() {
        return "FcmTokenData(token=" + this.token + ", device=" + this.device + ")";
    }

    public FcmTokenData(String token, String device) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(device, "device");
        this.token = token;
        this.device = device;
    }

    public final String getToken() {
        return this.token;
    }

    public /* synthetic */ FcmTokenData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "ANDROID" : str2);
    }

    public final String getDevice() {
        return this.device;
    }
}

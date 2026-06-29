package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;", "", "unitId", "", "type", "", "rate", "appVersion", "appName", "platform", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUnitId", "()I", "getType", "()Ljava/lang/String;", "getRate", "getAppVersion", "getAppName", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyItemFeedbackRequestData {

    @SerializedName("app_name")
    private final String appName;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;
    private final String platform;
    private final int rate;
    private final String type;

    @SerializedName("unit_id")
    private final int unitId;

    public static /* synthetic */ JourneyItemFeedbackRequestData copy$default(JourneyItemFeedbackRequestData journeyItemFeedbackRequestData, int i, String str, int i2, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = journeyItemFeedbackRequestData.unitId;
        }
        if ((i3 & 2) != 0) {
            str = journeyItemFeedbackRequestData.type;
        }
        if ((i3 & 4) != 0) {
            i2 = journeyItemFeedbackRequestData.rate;
        }
        if ((i3 & 8) != 0) {
            str2 = journeyItemFeedbackRequestData.appVersion;
        }
        if ((i3 & 16) != 0) {
            str3 = journeyItemFeedbackRequestData.appName;
        }
        if ((i3 & 32) != 0) {
            str4 = journeyItemFeedbackRequestData.platform;
        }
        String str5 = str3;
        String str6 = str4;
        return journeyItemFeedbackRequestData.copy(i, str, i2, str2, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUnitId() {
        return this.unitId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRate() {
        return this.rate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final JourneyItemFeedbackRequestData copy(int unitId, String type, int rate, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new JourneyItemFeedbackRequestData(unitId, type, rate, appVersion, appName, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyItemFeedbackRequestData)) {
            return false;
        }
        JourneyItemFeedbackRequestData journeyItemFeedbackRequestData = (JourneyItemFeedbackRequestData) other;
        return this.unitId == journeyItemFeedbackRequestData.unitId && Intrinsics.areEqual(this.type, journeyItemFeedbackRequestData.type) && this.rate == journeyItemFeedbackRequestData.rate && Intrinsics.areEqual(this.appVersion, journeyItemFeedbackRequestData.appVersion) && Intrinsics.areEqual(this.appName, journeyItemFeedbackRequestData.appName) && Intrinsics.areEqual(this.platform, journeyItemFeedbackRequestData.platform);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.unitId) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.rate)) * 31) + this.appVersion.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "JourneyItemFeedbackRequestData(unitId=" + this.unitId + ", type=" + this.type + ", rate=" + this.rate + ", appVersion=" + this.appVersion + ", appName=" + this.appName + ", platform=" + this.platform + ")";
    }

    public JourneyItemFeedbackRequestData(int i, String type, int i2, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.unitId = i;
        this.type = type;
        this.rate = i2;
        this.appVersion = appVersion;
        this.appName = appName;
        this.platform = platform;
    }

    public final int getUnitId() {
        return this.unitId;
    }

    public final String getType() {
        return this.type;
    }

    public final int getRate() {
        return this.rate;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppName() {
        return this.appName;
    }

    public /* synthetic */ JourneyItemFeedbackRequestData(int i, String str, int i2, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, str2, str3, (i3 & 32) != 0 ? "ANDROID" : str4);
    }

    public final String getPlatform() {
        return this.platform;
    }
}

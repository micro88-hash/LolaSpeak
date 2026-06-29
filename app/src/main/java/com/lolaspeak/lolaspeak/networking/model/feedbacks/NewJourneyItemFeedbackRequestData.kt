package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.login.LoginLogger;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003Jv\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "", "unit", "", "item", "text", "", "rate", "currentGlobalPosition", "episodeTips", "", "skipped", "appVersion", "appName", "platform", "<init>", "(IILjava/lang/String;Ljava/lang/Integer;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUnit", "()I", "getItem", "getText", "()Ljava/lang/String;", "getRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentGlobalPosition", "getEpisodeTips", "()Z", "getSkipped", "getAppVersion", "getAppName", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(IILjava/lang/String;Ljava/lang/Integer;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewJourneyItemFeedbackRequestData {

    @SerializedName("app_name")
    private final String appName;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    @SerializedName("current_global_position")
    private final int currentGlobalPosition;

    @SerializedName("episode_tips")
    private final boolean episodeTips;
    private final int item;
    private final String platform;
    private final Integer rate;
    private final boolean skipped;
    private final String text;
    private final int unit;

    public static /* synthetic */ NewJourneyItemFeedbackRequestData copy$default(NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData, int i, int i2, String str, Integer num, int i3, boolean z, boolean z2, String str2, String str3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = newJourneyItemFeedbackRequestData.unit;
        }
        if ((i4 & 2) != 0) {
            i2 = newJourneyItemFeedbackRequestData.item;
        }
        if ((i4 & 4) != 0) {
            str = newJourneyItemFeedbackRequestData.text;
        }
        if ((i4 & 8) != 0) {
            num = newJourneyItemFeedbackRequestData.rate;
        }
        if ((i4 & 16) != 0) {
            i3 = newJourneyItemFeedbackRequestData.currentGlobalPosition;
        }
        if ((i4 & 32) != 0) {
            z = newJourneyItemFeedbackRequestData.episodeTips;
        }
        if ((i4 & 64) != 0) {
            z2 = newJourneyItemFeedbackRequestData.skipped;
        }
        if ((i4 & 128) != 0) {
            str2 = newJourneyItemFeedbackRequestData.appVersion;
        }
        if ((i4 & 256) != 0) {
            str3 = newJourneyItemFeedbackRequestData.appName;
        }
        if ((i4 & 512) != 0) {
            str4 = newJourneyItemFeedbackRequestData.platform;
        }
        String str5 = str3;
        String str6 = str4;
        boolean z3 = z2;
        String str7 = str2;
        int i5 = i3;
        boolean z4 = z;
        return newJourneyItemFeedbackRequestData.copy(i, i2, str, num, i5, z4, z3, str7, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUnit() {
        return this.unit;
    }

    /* renamed from: component10, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItem() {
        return this.item;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getRate() {
        return this.rate;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCurrentGlobalPosition() {
        return this.currentGlobalPosition;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getEpisodeTips() {
        return this.episodeTips;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getSkipped() {
        return this.skipped;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    public final NewJourneyItemFeedbackRequestData copy(int unit, int item, String text, Integer rate, int currentGlobalPosition, boolean episodeTips, boolean skipped, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new NewJourneyItemFeedbackRequestData(unit, item, text, rate, currentGlobalPosition, episodeTips, skipped, appVersion, appName, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewJourneyItemFeedbackRequestData)) {
            return false;
        }
        NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData = (NewJourneyItemFeedbackRequestData) other;
        return this.unit == newJourneyItemFeedbackRequestData.unit && this.item == newJourneyItemFeedbackRequestData.item && Intrinsics.areEqual(this.text, newJourneyItemFeedbackRequestData.text) && Intrinsics.areEqual(this.rate, newJourneyItemFeedbackRequestData.rate) && this.currentGlobalPosition == newJourneyItemFeedbackRequestData.currentGlobalPosition && this.episodeTips == newJourneyItemFeedbackRequestData.episodeTips && this.skipped == newJourneyItemFeedbackRequestData.skipped && Intrinsics.areEqual(this.appVersion, newJourneyItemFeedbackRequestData.appVersion) && Intrinsics.areEqual(this.appName, newJourneyItemFeedbackRequestData.appName) && Intrinsics.areEqual(this.platform, newJourneyItemFeedbackRequestData.platform);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.unit) * 31) + Integer.hashCode(this.item)) * 31;
        String str = this.text;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.rate;
        return ((((((((((((hashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.currentGlobalPosition)) * 31) + Boolean.hashCode(this.episodeTips)) * 31) + Boolean.hashCode(this.skipped)) * 31) + this.appVersion.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "NewJourneyItemFeedbackRequestData(unit=" + this.unit + ", item=" + this.item + ", text=" + this.text + ", rate=" + this.rate + ", currentGlobalPosition=" + this.currentGlobalPosition + ", episodeTips=" + this.episodeTips + ", skipped=" + this.skipped + ", appVersion=" + this.appVersion + ", appName=" + this.appName + ", platform=" + this.platform + ")";
    }

    public NewJourneyItemFeedbackRequestData(int i, int i2, String str, Integer num, int i3, boolean z, boolean z2, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.unit = i;
        this.item = i2;
        this.text = str;
        this.rate = num;
        this.currentGlobalPosition = i3;
        this.episodeTips = z;
        this.skipped = z2;
        this.appVersion = appVersion;
        this.appName = appName;
        this.platform = platform;
    }

    public final int getUnit() {
        return this.unit;
    }

    public final int getItem() {
        return this.item;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final int getCurrentGlobalPosition() {
        return this.currentGlobalPosition;
    }

    public final boolean getEpisodeTips() {
        return this.episodeTips;
    }

    public final boolean getSkipped() {
        return this.skipped;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppName() {
        return this.appName;
    }

    public /* synthetic */ NewJourneyItemFeedbackRequestData(int i, int i2, String str, Integer num, int i3, boolean z, boolean z2, String str2, String str3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, num, i3, z, z2, str2, str3, (i4 & 512) != 0 ? "ANDROID" : str4);
    }

    public final String getPlatform() {
        return this.platform;
    }
}

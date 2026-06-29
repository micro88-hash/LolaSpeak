package com.lolaspeak.lolaspeak.networking.model.cancelsubscription;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.App;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelSubscriptionFeedbackData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/CancelSubscriptionFeedbackData;", "", "reasons", "", "", "text", "osVersion", "appVersion", "deviceModel", "source", "platform", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReasons", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "getOsVersion", "getAppVersion", "getDeviceModel", "getSource", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CancelSubscriptionFeedbackData {

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    private final String deviceModel;

    @SerializedName("os_version")
    private final String osVersion;
    private final String platform;
    private final List<String> reasons;
    private final String source;
    private final String text;

    public static /* synthetic */ CancelSubscriptionFeedbackData copy$default(CancelSubscriptionFeedbackData cancelSubscriptionFeedbackData, List list, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cancelSubscriptionFeedbackData.reasons;
        }
        if ((i & 2) != 0) {
            str = cancelSubscriptionFeedbackData.text;
        }
        if ((i & 4) != 0) {
            str2 = cancelSubscriptionFeedbackData.osVersion;
        }
        if ((i & 8) != 0) {
            str3 = cancelSubscriptionFeedbackData.appVersion;
        }
        if ((i & 16) != 0) {
            str4 = cancelSubscriptionFeedbackData.deviceModel;
        }
        if ((i & 32) != 0) {
            str5 = cancelSubscriptionFeedbackData.source;
        }
        if ((i & 64) != 0) {
            str6 = cancelSubscriptionFeedbackData.platform;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return cancelSubscriptionFeedbackData.copy(list, str, str10, str3, str9, str7, str8);
    }

    public final List<String> component1() {
        return this.reasons;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final CancelSubscriptionFeedbackData copy(List<String> reasons, String text, String osVersion, String appVersion, String deviceModel, String source, String platform) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new CancelSubscriptionFeedbackData(reasons, text, osVersion, appVersion, deviceModel, source, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelSubscriptionFeedbackData)) {
            return false;
        }
        CancelSubscriptionFeedbackData cancelSubscriptionFeedbackData = (CancelSubscriptionFeedbackData) other;
        return Intrinsics.areEqual(this.reasons, cancelSubscriptionFeedbackData.reasons) && Intrinsics.areEqual(this.text, cancelSubscriptionFeedbackData.text) && Intrinsics.areEqual(this.osVersion, cancelSubscriptionFeedbackData.osVersion) && Intrinsics.areEqual(this.appVersion, cancelSubscriptionFeedbackData.appVersion) && Intrinsics.areEqual(this.deviceModel, cancelSubscriptionFeedbackData.deviceModel) && Intrinsics.areEqual(this.source, cancelSubscriptionFeedbackData.source) && Intrinsics.areEqual(this.platform, cancelSubscriptionFeedbackData.platform);
    }

    public int hashCode() {
        return (((((((((((this.reasons.hashCode() * 31) + this.text.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.source.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "CancelSubscriptionFeedbackData(reasons=" + this.reasons + ", text=" + this.text + ", osVersion=" + this.osVersion + ", appVersion=" + this.appVersion + ", deviceModel=" + this.deviceModel + ", source=" + this.source + ", platform=" + this.platform + ")";
    }

    public CancelSubscriptionFeedbackData(List<String> reasons, String text, String osVersion, String appVersion, String deviceModel, String source, String platform) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.reasons = reasons;
        this.text = text;
        this.osVersion = osVersion;
        this.appVersion = appVersion;
        this.deviceModel = deviceModel;
        this.source = source;
        this.platform = platform;
    }

    public final List<String> getReasons() {
        return this.reasons;
    }

    public final String getText() {
        return this.text;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getSource() {
        return this.source;
    }

    public /* synthetic */ CancelSubscriptionFeedbackData(List list, String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, str3, str4, str5, (i & 64) != 0 ? "ANDROID" : str6);
    }

    public final String getPlatform() {
        return this.platform;
    }
}

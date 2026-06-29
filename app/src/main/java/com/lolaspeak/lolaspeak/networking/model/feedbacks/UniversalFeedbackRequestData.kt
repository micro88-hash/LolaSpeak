package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.App;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\t\u0010)\u001a\u00020\u0004HÆ\u0003Jz\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00061"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;", "", "reasons", "", "", "text", "rate", "", "itemId", "containerId", "osVersion", "appVersion", "deviceModel", "kind", "platform", "<init>", "(Ljava/util/List;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReasons", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "getRate", "()I", "getItemId", "getContainerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOsVersion", "getAppVersion", "getDeviceModel", "getKind", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/util/List;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UniversalFeedbackRequestData {

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    @SerializedName("container_id")
    private final Integer containerId;

    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    private final String deviceModel;

    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    private final int itemId;
    private final String kind;

    @SerializedName("os_version")
    private final String osVersion;
    private final String platform;
    private final int rate;
    private final List<String> reasons;
    private final String text;

    public static /* synthetic */ UniversalFeedbackRequestData copy$default(UniversalFeedbackRequestData universalFeedbackRequestData, List list, String str, int i, int i2, Integer num, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = universalFeedbackRequestData.reasons;
        }
        if ((i3 & 2) != 0) {
            str = universalFeedbackRequestData.text;
        }
        if ((i3 & 4) != 0) {
            i = universalFeedbackRequestData.rate;
        }
        if ((i3 & 8) != 0) {
            i2 = universalFeedbackRequestData.itemId;
        }
        if ((i3 & 16) != 0) {
            num = universalFeedbackRequestData.containerId;
        }
        if ((i3 & 32) != 0) {
            str2 = universalFeedbackRequestData.osVersion;
        }
        if ((i3 & 64) != 0) {
            str3 = universalFeedbackRequestData.appVersion;
        }
        if ((i3 & 128) != 0) {
            str4 = universalFeedbackRequestData.deviceModel;
        }
        if ((i3 & 256) != 0) {
            str5 = universalFeedbackRequestData.kind;
        }
        if ((i3 & 512) != 0) {
            str6 = universalFeedbackRequestData.platform;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        Integer num2 = num;
        String str11 = str2;
        return universalFeedbackRequestData.copy(list, str, i, i2, num2, str11, str9, str10, str7, str8);
    }

    public final List<String> component1() {
        return this.reasons;
    }

    /* renamed from: component10, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRate() {
        return this.rate;
    }

    /* renamed from: component4, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getContainerId() {
        return this.containerId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* renamed from: component9, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    public final UniversalFeedbackRequestData copy(List<String> reasons, String text, int rate, int itemId, Integer containerId, String osVersion, String appVersion, String deviceModel, String kind, String platform) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new UniversalFeedbackRequestData(reasons, text, rate, itemId, containerId, osVersion, appVersion, deviceModel, kind, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalFeedbackRequestData)) {
            return false;
        }
        UniversalFeedbackRequestData universalFeedbackRequestData = (UniversalFeedbackRequestData) other;
        return Intrinsics.areEqual(this.reasons, universalFeedbackRequestData.reasons) && Intrinsics.areEqual(this.text, universalFeedbackRequestData.text) && this.rate == universalFeedbackRequestData.rate && this.itemId == universalFeedbackRequestData.itemId && Intrinsics.areEqual(this.containerId, universalFeedbackRequestData.containerId) && Intrinsics.areEqual(this.osVersion, universalFeedbackRequestData.osVersion) && Intrinsics.areEqual(this.appVersion, universalFeedbackRequestData.appVersion) && Intrinsics.areEqual(this.deviceModel, universalFeedbackRequestData.deviceModel) && Intrinsics.areEqual(this.kind, universalFeedbackRequestData.kind) && Intrinsics.areEqual(this.platform, universalFeedbackRequestData.platform);
    }

    public int hashCode() {
        int hashCode = ((((((this.reasons.hashCode() * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.rate)) * 31) + Integer.hashCode(this.itemId)) * 31;
        Integer num = this.containerId;
        return ((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.osVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "UniversalFeedbackRequestData(reasons=" + this.reasons + ", text=" + this.text + ", rate=" + this.rate + ", itemId=" + this.itemId + ", containerId=" + this.containerId + ", osVersion=" + this.osVersion + ", appVersion=" + this.appVersion + ", deviceModel=" + this.deviceModel + ", kind=" + this.kind + ", platform=" + this.platform + ")";
    }

    public UniversalFeedbackRequestData(List<String> reasons, String text, int i, int i2, Integer num, String osVersion, String appVersion, String deviceModel, String kind, String platform) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.reasons = reasons;
        this.text = text;
        this.rate = i;
        this.itemId = i2;
        this.containerId = num;
        this.osVersion = osVersion;
        this.appVersion = appVersion;
        this.deviceModel = deviceModel;
        this.kind = kind;
        this.platform = platform;
    }

    public final List<String> getReasons() {
        return this.reasons;
    }

    public final String getText() {
        return this.text;
    }

    public final int getRate() {
        return this.rate;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final Integer getContainerId() {
        return this.containerId;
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

    public final String getKind() {
        return this.kind;
    }

    public /* synthetic */ UniversalFeedbackRequestData(List list, String str, int i, int i2, Integer num, String str2, String str3, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, i, i2, num, str2, str3, str4, str5, (i3 & 512) != 0 ? "ANDROID" : str6);
    }

    public final String getPlatform() {
        return this.platform;
    }
}

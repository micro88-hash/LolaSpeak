package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequestBody.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/RequestBody;", "", "event", "", "properties", "applicationInfo", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ApplicationInfo;", "deviceInfo", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/DeviceInfo;", "userInfo", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/UserInfo;", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ApplicationInfo;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/DeviceInfo;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/UserInfo;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getProperties", "()Ljava/lang/Object;", "getApplicationInfo", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ApplicationInfo;", "getDeviceInfo", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/DeviceInfo;", "getUserInfo", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/UserInfo;", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RequestBody {

    @SerializedName("application_info")
    private final ApplicationInfo applicationInfo;

    @SerializedName(DeviceRequestsHelper.DEVICE_INFO_PARAM)
    private final DeviceInfo deviceInfo;
    private final String event;
    private final Object properties;

    @SerializedName(SDKAnalyticsEvents.PARAMETER_SESSION_ID)
    private final String sessionId;

    @SerializedName("user_info")
    private final UserInfo userInfo;

    public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, Object obj, ApplicationInfo applicationInfo, DeviceInfo deviceInfo, UserInfo userInfo, String str2, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = requestBody.event;
        }
        if ((i & 2) != 0) {
            obj = requestBody.properties;
        }
        if ((i & 4) != 0) {
            applicationInfo = requestBody.applicationInfo;
        }
        if ((i & 8) != 0) {
            deviceInfo = requestBody.deviceInfo;
        }
        if ((i & 16) != 0) {
            userInfo = requestBody.userInfo;
        }
        if ((i & 32) != 0) {
            str2 = requestBody.sessionId;
        }
        UserInfo userInfo2 = userInfo;
        String str3 = str2;
        return requestBody.copy(str, obj, applicationInfo, deviceInfo, userInfo2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* renamed from: component2, reason: from getter */
    public final Object getProperties() {
        return this.properties;
    }

    /* renamed from: component3, reason: from getter */
    public final ApplicationInfo getApplicationInfo() {
        return this.applicationInfo;
    }

    /* renamed from: component4, reason: from getter */
    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final RequestBody copy(String event, Object properties, ApplicationInfo applicationInfo, DeviceInfo deviceInfo, UserInfo userInfo, String sessionId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new RequestBody(event, properties, applicationInfo, deviceInfo, userInfo, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestBody)) {
            return false;
        }
        RequestBody requestBody = (RequestBody) other;
        return Intrinsics.areEqual(this.event, requestBody.event) && Intrinsics.areEqual(this.properties, requestBody.properties) && Intrinsics.areEqual(this.applicationInfo, requestBody.applicationInfo) && Intrinsics.areEqual(this.deviceInfo, requestBody.deviceInfo) && Intrinsics.areEqual(this.userInfo, requestBody.userInfo) && Intrinsics.areEqual(this.sessionId, requestBody.sessionId);
    }

    public int hashCode() {
        return (((((((((this.event.hashCode() * 31) + this.properties.hashCode()) * 31) + this.applicationInfo.hashCode()) * 31) + this.deviceInfo.hashCode()) * 31) + this.userInfo.hashCode()) * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        return "RequestBody(event=" + this.event + ", properties=" + this.properties + ", applicationInfo=" + this.applicationInfo + ", deviceInfo=" + this.deviceInfo + ", userInfo=" + this.userInfo + ", sessionId=" + this.sessionId + ")";
    }

    public RequestBody(String event, Object properties, ApplicationInfo applicationInfo, DeviceInfo deviceInfo, UserInfo userInfo, String sessionId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.event = event;
        this.properties = properties;
        this.applicationInfo = applicationInfo;
        this.deviceInfo = deviceInfo;
        this.userInfo = userInfo;
        this.sessionId = sessionId;
    }

    public final String getEvent() {
        return this.event;
    }

    public final Object getProperties() {
        return this.properties;
    }

    public final ApplicationInfo getApplicationInfo() {
        return this.applicationInfo;
    }

    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}

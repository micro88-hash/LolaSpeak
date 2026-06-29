package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApplicationInfo.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ApplicationInfo;", "", "appVersion", "", "appBuildNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAppVersion", "()Ljava/lang/String;", "getAppBuildNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ApplicationInfo {

    @SerializedName("app_build_number")
    private final String appBuildNumber;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    public static /* synthetic */ ApplicationInfo copy$default(ApplicationInfo applicationInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationInfo.appVersion;
        }
        if ((i & 2) != 0) {
            str2 = applicationInfo.appBuildNumber;
        }
        return applicationInfo.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppBuildNumber() {
        return this.appBuildNumber;
    }

    public final ApplicationInfo copy(String appVersion, String appBuildNumber) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuildNumber, "appBuildNumber");
        return new ApplicationInfo(appVersion, appBuildNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationInfo)) {
            return false;
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) other;
        return Intrinsics.areEqual(this.appVersion, applicationInfo.appVersion) && Intrinsics.areEqual(this.appBuildNumber, applicationInfo.appBuildNumber);
    }

    public int hashCode() {
        return (this.appVersion.hashCode() * 31) + this.appBuildNumber.hashCode();
    }

    public String toString() {
        return "ApplicationInfo(appVersion=" + this.appVersion + ", appBuildNumber=" + this.appBuildNumber + ")";
    }

    public ApplicationInfo(String appVersion, String appBuildNumber) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuildNumber, "appBuildNumber");
        this.appVersion = appVersion;
        this.appBuildNumber = appBuildNumber;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppBuildNumber() {
        return this.appBuildNumber;
    }
}

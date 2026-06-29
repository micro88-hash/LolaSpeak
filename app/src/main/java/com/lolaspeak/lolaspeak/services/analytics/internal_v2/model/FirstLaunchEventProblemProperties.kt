package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchEventProblemProperties.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JH\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/FirstLaunchEventProblemProperties;", "", "error", "", "errorMessage", "", "eventVersion", "", "totalCores", "screenDiagInch", "", "<init>", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "getError", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getEventVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCores", "getScreenDiagInch", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/FirstLaunchEventProblemProperties;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FirstLaunchEventProblemProperties {
    private final boolean error;

    @SerializedName("error_message")
    private final String errorMessage;

    @SerializedName("event_version")
    private final Integer eventVersion;

    @SerializedName("screen_diag_inch")
    private final Float screenDiagInch;

    @SerializedName("total_cores")
    private final Integer totalCores;

    public static /* synthetic */ FirstLaunchEventProblemProperties copy$default(FirstLaunchEventProblemProperties firstLaunchEventProblemProperties, boolean z, String str, Integer num, Integer num2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            z = firstLaunchEventProblemProperties.error;
        }
        if ((i & 2) != 0) {
            str = firstLaunchEventProblemProperties.errorMessage;
        }
        if ((i & 4) != 0) {
            num = firstLaunchEventProblemProperties.eventVersion;
        }
        if ((i & 8) != 0) {
            num2 = firstLaunchEventProblemProperties.totalCores;
        }
        if ((i & 16) != 0) {
            f = firstLaunchEventProblemProperties.screenDiagInch;
        }
        Float f2 = f;
        Integer num3 = num;
        return firstLaunchEventProblemProperties.copy(z, str, num3, num2, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getEventVersion() {
        return this.eventVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getTotalCores() {
        return this.totalCores;
    }

    /* renamed from: component5, reason: from getter */
    public final Float getScreenDiagInch() {
        return this.screenDiagInch;
    }

    public final FirstLaunchEventProblemProperties copy(boolean error, String errorMessage, Integer eventVersion, Integer totalCores, Float screenDiagInch) {
        return new FirstLaunchEventProblemProperties(error, errorMessage, eventVersion, totalCores, screenDiagInch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstLaunchEventProblemProperties)) {
            return false;
        }
        FirstLaunchEventProblemProperties firstLaunchEventProblemProperties = (FirstLaunchEventProblemProperties) other;
        return this.error == firstLaunchEventProblemProperties.error && Intrinsics.areEqual(this.errorMessage, firstLaunchEventProblemProperties.errorMessage) && Intrinsics.areEqual(this.eventVersion, firstLaunchEventProblemProperties.eventVersion) && Intrinsics.areEqual(this.totalCores, firstLaunchEventProblemProperties.totalCores) && Intrinsics.areEqual((Object) this.screenDiagInch, (Object) firstLaunchEventProblemProperties.screenDiagInch);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.error) * 31;
        String str = this.errorMessage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.eventVersion;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalCores;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.screenDiagInch;
        return hashCode4 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "FirstLaunchEventProblemProperties(error=" + this.error + ", errorMessage=" + this.errorMessage + ", eventVersion=" + this.eventVersion + ", totalCores=" + this.totalCores + ", screenDiagInch=" + this.screenDiagInch + ")";
    }

    public FirstLaunchEventProblemProperties(boolean z, String str, Integer num, Integer num2, Float f) {
        this.error = z;
        this.errorMessage = str;
        this.eventVersion = num;
        this.totalCores = num2;
        this.screenDiagInch = f;
    }

    public final boolean getError() {
        return this.error;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Integer getEventVersion() {
        return this.eventVersion;
    }

    public final Integer getTotalCores() {
        return this.totalCores;
    }

    public final Float getScreenDiagInch() {
        return this.screenDiagInch;
    }
}

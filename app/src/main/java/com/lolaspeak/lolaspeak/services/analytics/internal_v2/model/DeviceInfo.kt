package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeviceInfo.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/DeviceInfo;", "", "network", "", "manufacturer", "model", "osVersion", "screenWidthInch", "", "screenHeightInch", "coreFrequencies", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFLjava/util/List;)V", "getNetwork", "()Ljava/lang/String;", "setNetwork", "(Ljava/lang/String;)V", "getManufacturer", "getModel", "getOsVersion", "getScreenWidthInch", "()F", "setScreenWidthInch", "(F)V", "getScreenHeightInch", "setScreenHeightInch", "getCoreFrequencies", "()Ljava/util/List;", "setCoreFrequencies", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DeviceInfo {

    @SerializedName("core_frequencies")
    private List<Integer> coreFrequencies;
    private final String manufacturer;
    private final String model;
    private String network;

    @SerializedName("os_version")
    private final String osVersion;

    @SerializedName("screen_height_inch")
    private float screenHeightInch;

    @SerializedName("screen_width_inch")
    private float screenWidthInch;

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, float f, float f2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceInfo.network;
        }
        if ((i & 2) != 0) {
            str2 = deviceInfo.manufacturer;
        }
        if ((i & 4) != 0) {
            str3 = deviceInfo.model;
        }
        if ((i & 8) != 0) {
            str4 = deviceInfo.osVersion;
        }
        if ((i & 16) != 0) {
            f = deviceInfo.screenWidthInch;
        }
        if ((i & 32) != 0) {
            f2 = deviceInfo.screenHeightInch;
        }
        if ((i & 64) != 0) {
            list = deviceInfo.coreFrequencies;
        }
        float f3 = f2;
        List list2 = list;
        float f4 = f;
        String str5 = str3;
        return deviceInfo.copy(str, str2, str5, str4, f4, f3, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* renamed from: component2, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final float getScreenWidthInch() {
        return this.screenWidthInch;
    }

    /* renamed from: component6, reason: from getter */
    public final float getScreenHeightInch() {
        return this.screenHeightInch;
    }

    public final List<Integer> component7() {
        return this.coreFrequencies;
    }

    public final DeviceInfo copy(String network, String manufacturer, String model, String osVersion, float screenWidthInch, float screenHeightInch, List<Integer> coreFrequencies) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(coreFrequencies, "coreFrequencies");
        return new DeviceInfo(network, manufacturer, model, osVersion, screenWidthInch, screenHeightInch, coreFrequencies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.areEqual(this.network, deviceInfo.network) && Intrinsics.areEqual(this.manufacturer, deviceInfo.manufacturer) && Intrinsics.areEqual(this.model, deviceInfo.model) && Intrinsics.areEqual(this.osVersion, deviceInfo.osVersion) && Float.compare(this.screenWidthInch, deviceInfo.screenWidthInch) == 0 && Float.compare(this.screenHeightInch, deviceInfo.screenHeightInch) == 0 && Intrinsics.areEqual(this.coreFrequencies, deviceInfo.coreFrequencies);
    }

    public int hashCode() {
        return (((((((((((this.network.hashCode() * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + Float.hashCode(this.screenWidthInch)) * 31) + Float.hashCode(this.screenHeightInch)) * 31) + this.coreFrequencies.hashCode();
    }

    public String toString() {
        return "DeviceInfo(network=" + this.network + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", osVersion=" + this.osVersion + ", screenWidthInch=" + this.screenWidthInch + ", screenHeightInch=" + this.screenHeightInch + ", coreFrequencies=" + this.coreFrequencies + ")";
    }

    public DeviceInfo(String network, String manufacturer, String model, String osVersion, float f, float f2, List<Integer> coreFrequencies) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(coreFrequencies, "coreFrequencies");
        this.network = network;
        this.manufacturer = manufacturer;
        this.model = model;
        this.osVersion = osVersion;
        this.screenWidthInch = f;
        this.screenHeightInch = f2;
        this.coreFrequencies = coreFrequencies;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final void setNetwork(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.network = str;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final float getScreenWidthInch() {
        return this.screenWidthInch;
    }

    public final void setScreenWidthInch(float f) {
        this.screenWidthInch = f;
    }

    public final float getScreenHeightInch() {
        return this.screenHeightInch;
    }

    public final void setScreenHeightInch(float f) {
        this.screenHeightInch = f;
    }

    public final List<Integer> getCoreFrequencies() {
        return this.coreFrequencies;
    }

    public final void setCoreFrequencies(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.coreFrequencies = list;
    }
}

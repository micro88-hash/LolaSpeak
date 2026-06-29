package com.lolaspeak.lolaspeak.modules.appiconselector.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIcon.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIcon;", "", "id", "", "component", "", "iconResource", "<init>", "(ILjava/lang/String;I)V", "getId", "()I", "getComponent", "()Ljava/lang/String;", "getIconResource", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AppIcon {
    private final String component;
    private final int iconResource;
    private final int id;

    public static /* synthetic */ AppIcon copy$default(AppIcon appIcon, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = appIcon.id;
        }
        if ((i3 & 2) != 0) {
            str = appIcon.component;
        }
        if ((i3 & 4) != 0) {
            i2 = appIcon.iconResource;
        }
        return appIcon.copy(i, str, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIconResource() {
        return this.iconResource;
    }

    public final AppIcon copy(int id, String component, int iconResource) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new AppIcon(id, component, iconResource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppIcon)) {
            return false;
        }
        AppIcon appIcon = (AppIcon) other;
        return this.id == appIcon.id && Intrinsics.areEqual(this.component, appIcon.component) && this.iconResource == appIcon.iconResource;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.component.hashCode()) * 31) + Integer.hashCode(this.iconResource);
    }

    public String toString() {
        return "AppIcon(id=" + this.id + ", component=" + this.component + ", iconResource=" + this.iconResource + ")";
    }

    public AppIcon(int i, String component, int i2) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.id = i;
        this.component = component;
        this.iconResource = i2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getComponent() {
        return this.component;
    }

    public final int getIconResource() {
        return this.iconResource;
    }
}

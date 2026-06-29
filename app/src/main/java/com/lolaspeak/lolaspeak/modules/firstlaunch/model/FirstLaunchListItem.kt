package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchListItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "", "id", "", "value", "", "label", "labelResource", "selected", "", "iconUrl", "iconResource", "centerText", "showCheckBox", "showIcon", "<init>", "(ILjava/lang/String;Ljava/lang/String;IZLjava/lang/String;IZZZ)V", "getId", "()I", "getValue", "()Ljava/lang/String;", "getLabel", "getLabelResource", "getSelected", "()Z", "getIconUrl", "getIconResource", "getCenterText", "getShowCheckBox", "getShowIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FirstLaunchListItem {
    private final boolean centerText;
    private final int iconResource;
    private final String iconUrl;
    private final int id;
    private final String label;
    private final int labelResource;
    private final boolean selected;
    private final boolean showCheckBox;
    private final boolean showIcon;
    private final String value;

    public static /* synthetic */ FirstLaunchListItem copy$default(FirstLaunchListItem firstLaunchListItem, int i, String str, String str2, int i2, boolean z, String str3, int i3, boolean z2, boolean z3, boolean z4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = firstLaunchListItem.id;
        }
        if ((i4 & 2) != 0) {
            str = firstLaunchListItem.value;
        }
        if ((i4 & 4) != 0) {
            str2 = firstLaunchListItem.label;
        }
        if ((i4 & 8) != 0) {
            i2 = firstLaunchListItem.labelResource;
        }
        if ((i4 & 16) != 0) {
            z = firstLaunchListItem.selected;
        }
        if ((i4 & 32) != 0) {
            str3 = firstLaunchListItem.iconUrl;
        }
        if ((i4 & 64) != 0) {
            i3 = firstLaunchListItem.iconResource;
        }
        if ((i4 & 128) != 0) {
            z2 = firstLaunchListItem.centerText;
        }
        if ((i4 & 256) != 0) {
            z3 = firstLaunchListItem.showCheckBox;
        }
        if ((i4 & 512) != 0) {
            z4 = firstLaunchListItem.showIcon;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        int i5 = i3;
        boolean z7 = z2;
        boolean z8 = z;
        String str4 = str3;
        return firstLaunchListItem.copy(i, str, str2, i2, z8, str4, i5, z7, z5, z6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getShowIcon() {
        return this.showIcon;
    }

    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component4, reason: from getter */
    public final int getLabelResource() {
        return this.labelResource;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getIconResource() {
        return this.iconResource;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCenterText() {
        return this.centerText;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getShowCheckBox() {
        return this.showCheckBox;
    }

    public final FirstLaunchListItem copy(int id, String value, String label, int labelResource, boolean selected, String iconUrl, int iconResource, boolean centerText, boolean showCheckBox, boolean showIcon) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new FirstLaunchListItem(id, value, label, labelResource, selected, iconUrl, iconResource, centerText, showCheckBox, showIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstLaunchListItem)) {
            return false;
        }
        FirstLaunchListItem firstLaunchListItem = (FirstLaunchListItem) other;
        return this.id == firstLaunchListItem.id && Intrinsics.areEqual(this.value, firstLaunchListItem.value) && Intrinsics.areEqual(this.label, firstLaunchListItem.label) && this.labelResource == firstLaunchListItem.labelResource && this.selected == firstLaunchListItem.selected && Intrinsics.areEqual(this.iconUrl, firstLaunchListItem.iconUrl) && this.iconResource == firstLaunchListItem.iconResource && this.centerText == firstLaunchListItem.centerText && this.showCheckBox == firstLaunchListItem.showCheckBox && this.showIcon == firstLaunchListItem.showIcon;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.id) * 31) + this.value.hashCode()) * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.labelResource)) * 31) + Boolean.hashCode(this.selected)) * 31) + this.iconUrl.hashCode()) * 31) + Integer.hashCode(this.iconResource)) * 31) + Boolean.hashCode(this.centerText)) * 31) + Boolean.hashCode(this.showCheckBox)) * 31) + Boolean.hashCode(this.showIcon);
    }

    public String toString() {
        return "FirstLaunchListItem(id=" + this.id + ", value=" + this.value + ", label=" + this.label + ", labelResource=" + this.labelResource + ", selected=" + this.selected + ", iconUrl=" + this.iconUrl + ", iconResource=" + this.iconResource + ", centerText=" + this.centerText + ", showCheckBox=" + this.showCheckBox + ", showIcon=" + this.showIcon + ")";
    }

    public FirstLaunchListItem(int i, String value, String label, int i2, boolean z, String iconUrl, int i3, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.id = i;
        this.value = value;
        this.label = label;
        this.labelResource = i2;
        this.selected = z;
        this.iconUrl = iconUrl;
        this.iconResource = i3;
        this.centerText = z2;
        this.showCheckBox = z3;
        this.showIcon = z4;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ FirstLaunchListItem(int r14, java.lang.String r15, java.lang.String r16, int r17, boolean r18, java.lang.String r19, int r20, boolean r21, boolean r22, boolean r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L9
            r1 = 0
            r10 = r1
            goto Lb
        L9:
            r10 = r21
        Lb:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 1
            if (r1 == 0) goto L12
            r11 = r2
            goto L14
        L12:
            r11 = r22
        L14:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L27
            r12 = r2
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r2 = r13
            goto L36
        L27:
            r12 = r23
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
        L36:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem.<init>(int, java.lang.String, java.lang.String, int, boolean, java.lang.String, int, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final int getId() {
        return this.id;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getLabelResource() {
        return this.labelResource;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final boolean getCenterText() {
        return this.centerText;
    }

    public final boolean getShowCheckBox() {
        return this.showCheckBox;
    }

    public final boolean getShowIcon() {
        return this.showIcon;
    }
}

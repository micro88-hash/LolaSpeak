package com.lolaspeak.lolaspeak.modules.journey.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyNextSectionItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "", "id", "", "name", "", "position", "image", "description", "totalLessons", "available", "", "showViewAllButton", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IZZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;ZZ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getImage", "getDescription", "getTotalLessons", "getAvailable", "()Z", "getShowViewAllButton", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyNextSectionItem {
    private final boolean available;
    private final String description;
    private final int id;
    private final String image;
    private final String name;
    private final int position;
    private final boolean showViewAllButton;
    private final int totalLessons;

    public static /* synthetic */ JourneyNextSectionItem copy$default(JourneyNextSectionItem journeyNextSectionItem, int i, String str, int i2, String str2, String str3, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = journeyNextSectionItem.id;
        }
        if ((i4 & 2) != 0) {
            str = journeyNextSectionItem.name;
        }
        if ((i4 & 4) != 0) {
            i2 = journeyNextSectionItem.position;
        }
        if ((i4 & 8) != 0) {
            str2 = journeyNextSectionItem.image;
        }
        if ((i4 & 16) != 0) {
            str3 = journeyNextSectionItem.description;
        }
        if ((i4 & 32) != 0) {
            i3 = journeyNextSectionItem.totalLessons;
        }
        if ((i4 & 64) != 0) {
            z = journeyNextSectionItem.available;
        }
        if ((i4 & 128) != 0) {
            z2 = journeyNextSectionItem.showViewAllButton;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str4 = str3;
        int i5 = i3;
        return journeyNextSectionItem.copy(i, str, i2, str2, str4, i5, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTotalLessons() {
        return this.totalLessons;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShowViewAllButton() {
        return this.showViewAllButton;
    }

    public final JourneyNextSectionItem copy(int id, String name, int position, String image, String description, int totalLessons, boolean available, boolean showViewAllButton) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(description, "description");
        return new JourneyNextSectionItem(id, name, position, image, description, totalLessons, available, showViewAllButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyNextSectionItem)) {
            return false;
        }
        JourneyNextSectionItem journeyNextSectionItem = (JourneyNextSectionItem) other;
        return this.id == journeyNextSectionItem.id && Intrinsics.areEqual(this.name, journeyNextSectionItem.name) && this.position == journeyNextSectionItem.position && Intrinsics.areEqual(this.image, journeyNextSectionItem.image) && Intrinsics.areEqual(this.description, journeyNextSectionItem.description) && this.totalLessons == journeyNextSectionItem.totalLessons && this.available == journeyNextSectionItem.available && this.showViewAllButton == journeyNextSectionItem.showViewAllButton;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.image.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.totalLessons)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.showViewAllButton);
    }

    public String toString() {
        return "JourneyNextSectionItem(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", image=" + this.image + ", description=" + this.description + ", totalLessons=" + this.totalLessons + ", available=" + this.available + ", showViewAllButton=" + this.showViewAllButton + ")";
    }

    public JourneyNextSectionItem(int i, String name, int i2, String image, String description, int i3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = i;
        this.name = name;
        this.position = i2;
        this.image = image;
        this.description = description;
        this.totalLessons = i3;
        this.available = z;
        this.showViewAllButton = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getTotalLessons() {
        return this.totalLessons;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getShowViewAllButton() {
        return this.showViewAllButton;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JourneyNextSectionItem(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection r11, boolean r12, boolean r13) {
        /*
            r10 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r2 = r11.getId()
            java.lang.String r3 = r11.getName()
            int r4 = r11.getPosition()
            java.lang.String r0 = r11.getImage()
            java.lang.String r1 = ""
            if (r0 != 0) goto L1b
            r5 = r1
            goto L1c
        L1b:
            r5 = r0
        L1c:
            java.lang.String r0 = r11.getDescription()
            if (r0 != 0) goto L24
            r6 = r1
            goto L25
        L24:
            r6 = r0
        L25:
            int r7 = r11.getNumberOfItems()
            r1 = r10
            r8 = r12
            r9 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem.<init>(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection, boolean, boolean):void");
    }
}

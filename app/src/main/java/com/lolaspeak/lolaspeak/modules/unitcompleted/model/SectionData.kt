package com.lolaspeak.lolaspeak.modules.unitcompleted.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/SectionData;", "", "sectionNumber", "", "sectionName", "", "sectionImage", "sectionLessons", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getSectionNumber", "()I", "getSectionName", "()Ljava/lang/String;", "getSectionImage", "getSectionLessons", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SectionData {
    private final String sectionImage;
    private final int sectionLessons;
    private final String sectionName;
    private final int sectionNumber;

    public static /* synthetic */ SectionData copy$default(SectionData sectionData, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sectionData.sectionNumber;
        }
        if ((i3 & 2) != 0) {
            str = sectionData.sectionName;
        }
        if ((i3 & 4) != 0) {
            str2 = sectionData.sectionImage;
        }
        if ((i3 & 8) != 0) {
            i2 = sectionData.sectionLessons;
        }
        return sectionData.copy(i, str, str2, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSectionNumber() {
        return this.sectionNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSectionName() {
        return this.sectionName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSectionImage() {
        return this.sectionImage;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSectionLessons() {
        return this.sectionLessons;
    }

    public final SectionData copy(int sectionNumber, String sectionName, String sectionImage, int sectionLessons) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        return new SectionData(sectionNumber, sectionName, sectionImage, sectionLessons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionData)) {
            return false;
        }
        SectionData sectionData = (SectionData) other;
        return this.sectionNumber == sectionData.sectionNumber && Intrinsics.areEqual(this.sectionName, sectionData.sectionName) && Intrinsics.areEqual(this.sectionImage, sectionData.sectionImage) && this.sectionLessons == sectionData.sectionLessons;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.sectionNumber) * 31) + this.sectionName.hashCode()) * 31) + this.sectionImage.hashCode()) * 31) + Integer.hashCode(this.sectionLessons);
    }

    public String toString() {
        return "SectionData(sectionNumber=" + this.sectionNumber + ", sectionName=" + this.sectionName + ", sectionImage=" + this.sectionImage + ", sectionLessons=" + this.sectionLessons + ")";
    }

    public SectionData(int i, String sectionName, String sectionImage, int i2) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        this.sectionNumber = i;
        this.sectionName = sectionName;
        this.sectionImage = sectionImage;
        this.sectionLessons = i2;
    }

    public final int getSectionNumber() {
        return this.sectionNumber;
    }

    public final String getSectionName() {
        return this.sectionName;
    }

    public final String getSectionImage() {
        return this.sectionImage;
    }

    public final int getSectionLessons() {
        return this.sectionLessons;
    }
}

package com.lolaspeak.lolaspeak.modules.estimatedresults.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/model/EstimatedResultItem;", "", "position", "", "periodRes", "periodValue", "resultColor", "", "resultValue", "coverImage", "resultDescription", "learnToText", "<init>", "(IIILjava/lang/String;IIII)V", "getPosition", "()I", "getPeriodRes", "getPeriodValue", "getResultColor", "()Ljava/lang/String;", "getResultValue", "getCoverImage", "getResultDescription", "getLearnToText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EstimatedResultItem {
    private final int coverImage;
    private final int learnToText;
    private final int periodRes;
    private final int periodValue;
    private final int position;
    private final String resultColor;
    private final int resultDescription;
    private final int resultValue;

    public static /* synthetic */ EstimatedResultItem copy$default(EstimatedResultItem estimatedResultItem, int i, int i2, int i3, String str, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = estimatedResultItem.position;
        }
        if ((i8 & 2) != 0) {
            i2 = estimatedResultItem.periodRes;
        }
        if ((i8 & 4) != 0) {
            i3 = estimatedResultItem.periodValue;
        }
        if ((i8 & 8) != 0) {
            str = estimatedResultItem.resultColor;
        }
        if ((i8 & 16) != 0) {
            i4 = estimatedResultItem.resultValue;
        }
        if ((i8 & 32) != 0) {
            i5 = estimatedResultItem.coverImage;
        }
        if ((i8 & 64) != 0) {
            i6 = estimatedResultItem.resultDescription;
        }
        if ((i8 & 128) != 0) {
            i7 = estimatedResultItem.learnToText;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = i4;
        int i12 = i5;
        return estimatedResultItem.copy(i, i2, i3, str, i11, i12, i9, i10);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPeriodRes() {
        return this.periodRes;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPeriodValue() {
        return this.periodValue;
    }

    /* renamed from: component4, reason: from getter */
    public final String getResultColor() {
        return this.resultColor;
    }

    /* renamed from: component5, reason: from getter */
    public final int getResultValue() {
        return this.resultValue;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component7, reason: from getter */
    public final int getResultDescription() {
        return this.resultDescription;
    }

    /* renamed from: component8, reason: from getter */
    public final int getLearnToText() {
        return this.learnToText;
    }

    public final EstimatedResultItem copy(int position, int periodRes, int periodValue, String resultColor, int resultValue, int coverImage, int resultDescription, int learnToText) {
        Intrinsics.checkNotNullParameter(resultColor, "resultColor");
        return new EstimatedResultItem(position, periodRes, periodValue, resultColor, resultValue, coverImage, resultDescription, learnToText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimatedResultItem)) {
            return false;
        }
        EstimatedResultItem estimatedResultItem = (EstimatedResultItem) other;
        return this.position == estimatedResultItem.position && this.periodRes == estimatedResultItem.periodRes && this.periodValue == estimatedResultItem.periodValue && Intrinsics.areEqual(this.resultColor, estimatedResultItem.resultColor) && this.resultValue == estimatedResultItem.resultValue && this.coverImage == estimatedResultItem.coverImage && this.resultDescription == estimatedResultItem.resultDescription && this.learnToText == estimatedResultItem.learnToText;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.position) * 31) + Integer.hashCode(this.periodRes)) * 31) + Integer.hashCode(this.periodValue)) * 31) + this.resultColor.hashCode()) * 31) + Integer.hashCode(this.resultValue)) * 31) + Integer.hashCode(this.coverImage)) * 31) + Integer.hashCode(this.resultDescription)) * 31) + Integer.hashCode(this.learnToText);
    }

    public String toString() {
        return "EstimatedResultItem(position=" + this.position + ", periodRes=" + this.periodRes + ", periodValue=" + this.periodValue + ", resultColor=" + this.resultColor + ", resultValue=" + this.resultValue + ", coverImage=" + this.coverImage + ", resultDescription=" + this.resultDescription + ", learnToText=" + this.learnToText + ")";
    }

    public EstimatedResultItem(int i, int i2, int i3, String resultColor, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(resultColor, "resultColor");
        this.position = i;
        this.periodRes = i2;
        this.periodValue = i3;
        this.resultColor = resultColor;
        this.resultValue = i4;
        this.coverImage = i5;
        this.resultDescription = i6;
        this.learnToText = i7;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPeriodRes() {
        return this.periodRes;
    }

    public final int getPeriodValue() {
        return this.periodValue;
    }

    public final String getResultColor() {
        return this.resultColor;
    }

    public final int getResultValue() {
        return this.resultValue;
    }

    public final int getCoverImage() {
        return this.coverImage;
    }

    public final int getResultDescription() {
        return this.resultDescription;
    }

    public final int getLearnToText() {
        return this.learnToText;
    }
}

package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PuzzleSourceWordItem.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleSourceWordItem;", "", "id", "", "text", "", "isSelected", "", "<init>", "(ILjava/lang/String;Z)V", "getId", "()I", "getText", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PuzzleSourceWordItem {
    private final int id;
    private final boolean isSelected;
    private final String text;

    public static /* synthetic */ PuzzleSourceWordItem copy$default(PuzzleSourceWordItem puzzleSourceWordItem, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = puzzleSourceWordItem.id;
        }
        if ((i2 & 2) != 0) {
            str = puzzleSourceWordItem.text;
        }
        if ((i2 & 4) != 0) {
            z = puzzleSourceWordItem.isSelected;
        }
        return puzzleSourceWordItem.copy(i, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final PuzzleSourceWordItem copy(int id, String text, boolean isSelected) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new PuzzleSourceWordItem(id, text, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PuzzleSourceWordItem)) {
            return false;
        }
        PuzzleSourceWordItem puzzleSourceWordItem = (PuzzleSourceWordItem) other;
        return this.id == puzzleSourceWordItem.id && Intrinsics.areEqual(this.text, puzzleSourceWordItem.text) && this.isSelected == puzzleSourceWordItem.isSelected;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "PuzzleSourceWordItem(id=" + this.id + ", text=" + this.text + ", isSelected=" + this.isSelected + ")";
    }

    public PuzzleSourceWordItem(int i, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = i;
        this.text = text;
        this.isSelected = z;
    }

    public /* synthetic */ PuzzleSourceWordItem(int i, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? false : z);
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}

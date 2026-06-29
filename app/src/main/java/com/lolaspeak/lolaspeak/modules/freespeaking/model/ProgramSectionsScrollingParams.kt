package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: ProgramSectionsScrollingParams.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/ProgramSectionsScrollingParams;", "", "isScrollingNeeded", "", "scrollToSectionIndex", "", "scrollToItemIndex", "<init>", "(ZII)V", "()Z", "getScrollToSectionIndex", "()I", "getScrollToItemIndex", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ProgramSectionsScrollingParams {
    private final boolean isScrollingNeeded;
    private final int scrollToItemIndex;
    private final int scrollToSectionIndex;

    public static /* synthetic */ ProgramSectionsScrollingParams copy$default(ProgramSectionsScrollingParams programSectionsScrollingParams, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = programSectionsScrollingParams.isScrollingNeeded;
        }
        if ((i3 & 2) != 0) {
            i = programSectionsScrollingParams.scrollToSectionIndex;
        }
        if ((i3 & 4) != 0) {
            i2 = programSectionsScrollingParams.scrollToItemIndex;
        }
        return programSectionsScrollingParams.copy(z, i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsScrollingNeeded() {
        return this.isScrollingNeeded;
    }

    /* renamed from: component2, reason: from getter */
    public final int getScrollToSectionIndex() {
        return this.scrollToSectionIndex;
    }

    /* renamed from: component3, reason: from getter */
    public final int getScrollToItemIndex() {
        return this.scrollToItemIndex;
    }

    public final ProgramSectionsScrollingParams copy(boolean isScrollingNeeded, int scrollToSectionIndex, int scrollToItemIndex) {
        return new ProgramSectionsScrollingParams(isScrollingNeeded, scrollToSectionIndex, scrollToItemIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgramSectionsScrollingParams)) {
            return false;
        }
        ProgramSectionsScrollingParams programSectionsScrollingParams = (ProgramSectionsScrollingParams) other;
        return this.isScrollingNeeded == programSectionsScrollingParams.isScrollingNeeded && this.scrollToSectionIndex == programSectionsScrollingParams.scrollToSectionIndex && this.scrollToItemIndex == programSectionsScrollingParams.scrollToItemIndex;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isScrollingNeeded) * 31) + Integer.hashCode(this.scrollToSectionIndex)) * 31) + Integer.hashCode(this.scrollToItemIndex);
    }

    public String toString() {
        return "ProgramSectionsScrollingParams(isScrollingNeeded=" + this.isScrollingNeeded + ", scrollToSectionIndex=" + this.scrollToSectionIndex + ", scrollToItemIndex=" + this.scrollToItemIndex + ")";
    }

    public ProgramSectionsScrollingParams(boolean z, int i, int i2) {
        this.isScrollingNeeded = z;
        this.scrollToSectionIndex = i;
        this.scrollToItemIndex = i2;
    }

    public final boolean isScrollingNeeded() {
        return this.isScrollingNeeded;
    }

    public final int getScrollToSectionIndex() {
        return this.scrollToSectionIndex;
    }

    public final int getScrollToItemIndex() {
        return this.scrollToItemIndex;
    }
}

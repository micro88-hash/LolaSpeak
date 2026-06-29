package com.lolaspeak.lolaspeak.modules.studybuddyreward.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyResultGroup.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "", "items", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "isCorrect", "", "isExpanded", "<init>", "(Ljava/util/List;ZZ)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "()Z", "setExpanded", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyResultGroup {
    private final boolean isCorrect;
    private boolean isExpanded;
    private List<StudyBuddyResultItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyBuddyResultGroup copy$default(StudyBuddyResultGroup studyBuddyResultGroup, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = studyBuddyResultGroup.items;
        }
        if ((i & 2) != 0) {
            z = studyBuddyResultGroup.isCorrect;
        }
        if ((i & 4) != 0) {
            z2 = studyBuddyResultGroup.isExpanded;
        }
        return studyBuddyResultGroup.copy(list, z, z2);
    }

    public final List<StudyBuddyResultItem> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsCorrect() {
        return this.isCorrect;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final StudyBuddyResultGroup copy(List<StudyBuddyResultItem> items, boolean isCorrect, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new StudyBuddyResultGroup(items, isCorrect, isExpanded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyResultGroup)) {
            return false;
        }
        StudyBuddyResultGroup studyBuddyResultGroup = (StudyBuddyResultGroup) other;
        return Intrinsics.areEqual(this.items, studyBuddyResultGroup.items) && this.isCorrect == studyBuddyResultGroup.isCorrect && this.isExpanded == studyBuddyResultGroup.isExpanded;
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + Boolean.hashCode(this.isCorrect)) * 31) + Boolean.hashCode(this.isExpanded);
    }

    public String toString() {
        return "StudyBuddyResultGroup(items=" + this.items + ", isCorrect=" + this.isCorrect + ", isExpanded=" + this.isExpanded + ")";
    }

    public StudyBuddyResultGroup(List<StudyBuddyResultItem> items, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.isCorrect = z;
        this.isExpanded = z2;
    }

    public /* synthetic */ StudyBuddyResultGroup(List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, z, (i & 4) != 0 ? false : z2);
    }

    public final List<StudyBuddyResultItem> getItems() {
        return this.items;
    }

    public final void setItems(List<StudyBuddyResultItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final boolean isCorrect() {
        return this.isCorrect;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }
}

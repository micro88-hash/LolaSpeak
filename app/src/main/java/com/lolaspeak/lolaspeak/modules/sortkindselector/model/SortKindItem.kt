package com.lolaspeak.lolaspeak.modules.sortkindselector.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindItem.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "Landroid/os/Parcelable;", "kind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "isSelected", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "()Z", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SortKindItem implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isSelected;
    private final SortKind kind;

    public static /* synthetic */ SortKindItem copy$default(SortKindItem sortKindItem, SortKind sortKind, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            sortKind = sortKindItem.kind;
        }
        if ((i & 2) != 0) {
            z = sortKindItem.isSelected;
        }
        return sortKindItem.copy(sortKind, z);
    }

    /* renamed from: component1, reason: from getter */
    public final SortKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final SortKindItem copy(SortKind kind, boolean isSelected) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new SortKindItem(kind, isSelected);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortKindItem)) {
            return false;
        }
        SortKindItem sortKindItem = (SortKindItem) other;
        return this.kind == sortKindItem.kind && this.isSelected == sortKindItem.isSelected;
    }

    public int hashCode() {
        return (this.kind.hashCode() * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "SortKindItem(kind=" + this.kind + ", isSelected=" + this.isSelected + ")";
    }

    public SortKindItem(SortKind kind, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.isSelected = z;
    }

    public final SortKind getKind() {
        return this.kind;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SortKindItem(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.io.Serializable r0 = r3.readSerializable()
            boolean r1 = r0 instanceof com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
            if (r1 == 0) goto L10
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r0 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r0
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L15
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r0 = com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind.CREATED_DESC
        L15:
            byte r3 = r3.readByte()
            if (r3 == 0) goto L1d
            r3 = 1
            goto L1e
        L1d:
            r3 = 0
        L1e:
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.kind);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }

    /* compiled from: SortKindItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<SortKindItem> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortKindItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SortKindItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortKindItem[] newArray(int size) {
            return new SortKindItem[size];
        }
    }
}

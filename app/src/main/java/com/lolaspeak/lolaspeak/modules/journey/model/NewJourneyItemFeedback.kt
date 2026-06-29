package com.lolaspeak.lolaspeak.modules.journey.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewJourneyItemFeedback.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "Landroid/os/Parcelable;", "unitId", "", "itemId", "rate", "currentGlobalPosition", "episodeTips", "", "<init>", "(IIIIZ)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getUnitId", "()I", "getItemId", "getRate", "getCurrentGlobalPosition", "getEpisodeTips", "()Z", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewJourneyItemFeedback implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int currentGlobalPosition;
    private final boolean episodeTips;
    private final int itemId;
    private final int rate;
    private final int unitId;

    public static /* synthetic */ NewJourneyItemFeedback copy$default(NewJourneyItemFeedback newJourneyItemFeedback, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = newJourneyItemFeedback.unitId;
        }
        if ((i5 & 2) != 0) {
            i2 = newJourneyItemFeedback.itemId;
        }
        if ((i5 & 4) != 0) {
            i3 = newJourneyItemFeedback.rate;
        }
        if ((i5 & 8) != 0) {
            i4 = newJourneyItemFeedback.currentGlobalPosition;
        }
        if ((i5 & 16) != 0) {
            z = newJourneyItemFeedback.episodeTips;
        }
        boolean z2 = z;
        int i6 = i3;
        return newJourneyItemFeedback.copy(i, i2, i6, i4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUnitId() {
        return this.unitId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRate() {
        return this.rate;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCurrentGlobalPosition() {
        return this.currentGlobalPosition;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEpisodeTips() {
        return this.episodeTips;
    }

    public final NewJourneyItemFeedback copy(int unitId, int itemId, int rate, int currentGlobalPosition, boolean episodeTips) {
        return new NewJourneyItemFeedback(unitId, itemId, rate, currentGlobalPosition, episodeTips);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewJourneyItemFeedback)) {
            return false;
        }
        NewJourneyItemFeedback newJourneyItemFeedback = (NewJourneyItemFeedback) other;
        return this.unitId == newJourneyItemFeedback.unitId && this.itemId == newJourneyItemFeedback.itemId && this.rate == newJourneyItemFeedback.rate && this.currentGlobalPosition == newJourneyItemFeedback.currentGlobalPosition && this.episodeTips == newJourneyItemFeedback.episodeTips;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.unitId) * 31) + Integer.hashCode(this.itemId)) * 31) + Integer.hashCode(this.rate)) * 31) + Integer.hashCode(this.currentGlobalPosition)) * 31) + Boolean.hashCode(this.episodeTips);
    }

    public String toString() {
        return "NewJourneyItemFeedback(unitId=" + this.unitId + ", itemId=" + this.itemId + ", rate=" + this.rate + ", currentGlobalPosition=" + this.currentGlobalPosition + ", episodeTips=" + this.episodeTips + ")";
    }

    public NewJourneyItemFeedback(int i, int i2, int i3, int i4, boolean z) {
        this.unitId = i;
        this.itemId = i2;
        this.rate = i3;
        this.currentGlobalPosition = i4;
        this.episodeTips = z;
    }

    public final int getUnitId() {
        return this.unitId;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final int getRate() {
        return this.rate;
    }

    public final int getCurrentGlobalPosition() {
        return this.currentGlobalPosition;
    }

    public final boolean getEpisodeTips() {
        return this.episodeTips;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewJourneyItemFeedback(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readByte() != 0);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.unitId);
        parcel.writeInt(this.itemId);
        parcel.writeInt(this.rate);
        parcel.writeInt(this.currentGlobalPosition);
        parcel.writeByte(this.episodeTips ? (byte) 1 : (byte) 0);
    }

    /* compiled from: NewJourneyItemFeedback.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<NewJourneyItemFeedback> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NewJourneyItemFeedback createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NewJourneyItemFeedback(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NewJourneyItemFeedback[] newArray(int size) {
            return new NewJourneyItemFeedback[size];
        }
    }
}

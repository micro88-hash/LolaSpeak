package com.lolaspeak.lolaspeak.networking.model.grammar;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarNextPractice.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010$\u001a\u00020\u0003J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "Landroid/os/Parcelable;", "id", "", "type", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "state", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;", "started", "", "programId", "locked", "cefrLevel", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarCefrLevel;", "<init>", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;ZIZLcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarCefrLevel;)V", "getId", "()I", "getType", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "getState", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;", "getStarted", "()Z", "getProgramId", "getLocked", "getCefrLevel", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarCefrLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarNextPractice implements Parcelable {
    public static final Parcelable.Creator<GrammarNextPractice> CREATOR = new Creator();

    @SerializedName("cefr_level")
    private final GrammarCefrLevel cefrLevel;
    private final int id;
    private final boolean locked;

    @SerializedName("program_id")
    private final int programId;
    private final boolean started;
    private final GrammarExerciseState state;
    private final GrammarExerciseType type;

    /* compiled from: GrammarNextPractice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GrammarNextPractice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GrammarNextPractice createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            GrammarExerciseType valueOf = GrammarExerciseType.valueOf(parcel.readString());
            GrammarExerciseState valueOf2 = GrammarExerciseState.valueOf(parcel.readString());
            boolean z3 = true;
            if (parcel.readInt() != 0) {
                z = true;
                z2 = false;
            } else {
                z = true;
                z3 = false;
                z2 = false;
            }
            int readInt2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            return new GrammarNextPractice(readInt, valueOf, valueOf2, z3, readInt2, z2, GrammarCefrLevel.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GrammarNextPractice[] newArray(int i) {
            return new GrammarNextPractice[i];
        }
    }

    public static /* synthetic */ GrammarNextPractice copy$default(GrammarNextPractice grammarNextPractice, int i, GrammarExerciseType grammarExerciseType, GrammarExerciseState grammarExerciseState, boolean z, int i2, boolean z2, GrammarCefrLevel grammarCefrLevel, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = grammarNextPractice.id;
        }
        if ((i3 & 2) != 0) {
            grammarExerciseType = grammarNextPractice.type;
        }
        if ((i3 & 4) != 0) {
            grammarExerciseState = grammarNextPractice.state;
        }
        if ((i3 & 8) != 0) {
            z = grammarNextPractice.started;
        }
        if ((i3 & 16) != 0) {
            i2 = grammarNextPractice.programId;
        }
        if ((i3 & 32) != 0) {
            z2 = grammarNextPractice.locked;
        }
        if ((i3 & 64) != 0) {
            grammarCefrLevel = grammarNextPractice.cefrLevel;
        }
        boolean z3 = z2;
        GrammarCefrLevel grammarCefrLevel2 = grammarCefrLevel;
        int i4 = i2;
        GrammarExerciseState grammarExerciseState2 = grammarExerciseState;
        return grammarNextPractice.copy(i, grammarExerciseType, grammarExerciseState2, z, i4, z3, grammarCefrLevel2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final GrammarExerciseType getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final GrammarExerciseState getState() {
        return this.state;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component5, reason: from getter */
    public final int getProgramId() {
        return this.programId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* renamed from: component7, reason: from getter */
    public final GrammarCefrLevel getCefrLevel() {
        return this.cefrLevel;
    }

    public final GrammarNextPractice copy(int id, GrammarExerciseType type, GrammarExerciseState state, boolean started, int programId, boolean locked, GrammarCefrLevel cefrLevel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cefrLevel, "cefrLevel");
        return new GrammarNextPractice(id, type, state, started, programId, locked, cefrLevel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarNextPractice)) {
            return false;
        }
        GrammarNextPractice grammarNextPractice = (GrammarNextPractice) other;
        return this.id == grammarNextPractice.id && this.type == grammarNextPractice.type && this.state == grammarNextPractice.state && this.started == grammarNextPractice.started && this.programId == grammarNextPractice.programId && this.locked == grammarNextPractice.locked && Intrinsics.areEqual(this.cefrLevel, grammarNextPractice.cefrLevel);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.started)) * 31) + Integer.hashCode(this.programId)) * 31) + Boolean.hashCode(this.locked)) * 31) + this.cefrLevel.hashCode();
    }

    public String toString() {
        return "GrammarNextPractice(id=" + this.id + ", type=" + this.type + ", state=" + this.state + ", started=" + this.started + ", programId=" + this.programId + ", locked=" + this.locked + ", cefrLevel=" + this.cefrLevel + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.type.name());
        dest.writeString(this.state.name());
        dest.writeInt(this.started ? 1 : 0);
        dest.writeInt(this.programId);
        dest.writeInt(this.locked ? 1 : 0);
        this.cefrLevel.writeToParcel(dest, flags);
    }

    public GrammarNextPractice(int i, GrammarExerciseType type, GrammarExerciseState state, boolean z, int i2, boolean z2, GrammarCefrLevel cefrLevel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cefrLevel, "cefrLevel");
        this.id = i;
        this.type = type;
        this.state = state;
        this.started = z;
        this.programId = i2;
        this.locked = z2;
        this.cefrLevel = cefrLevel;
    }

    public final int getId() {
        return this.id;
    }

    public final GrammarExerciseType getType() {
        return this.type;
    }

    public final GrammarExerciseState getState() {
        return this.state;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final int getProgramId() {
        return this.programId;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final GrammarCefrLevel getCefrLevel() {
        return this.cefrLevel;
    }
}

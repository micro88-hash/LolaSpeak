package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarExercise.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "", "id", "", "type", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "state", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;", "started", "", "<init>", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;Z)V", "getId", "()I", "getType", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "getState", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;", "getStarted", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarExercise {
    private final int id;
    private final boolean started;
    private final GrammarExerciseState state;
    private final GrammarExerciseType type;

    public static /* synthetic */ GrammarExercise copy$default(GrammarExercise grammarExercise, int i, GrammarExerciseType grammarExerciseType, GrammarExerciseState grammarExerciseState, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarExercise.id;
        }
        if ((i2 & 2) != 0) {
            grammarExerciseType = grammarExercise.type;
        }
        if ((i2 & 4) != 0) {
            grammarExerciseState = grammarExercise.state;
        }
        if ((i2 & 8) != 0) {
            z = grammarExercise.started;
        }
        return grammarExercise.copy(i, grammarExerciseType, grammarExerciseState, z);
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

    public final GrammarExercise copy(int id, GrammarExerciseType type, GrammarExerciseState state, boolean started) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new GrammarExercise(id, type, state, started);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarExercise)) {
            return false;
        }
        GrammarExercise grammarExercise = (GrammarExercise) other;
        return this.id == grammarExercise.id && this.type == grammarExercise.type && this.state == grammarExercise.state && this.started == grammarExercise.started;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.started);
    }

    public String toString() {
        return "GrammarExercise(id=" + this.id + ", type=" + this.type + ", state=" + this.state + ", started=" + this.started + ")";
    }

    public GrammarExercise(int i, GrammarExerciseType type, GrammarExerciseState state, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.type = type;
        this.state = state;
        this.started = z;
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
}

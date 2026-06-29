package com.lolaspeak.lolaspeak.networking.model.grammar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarExerciseState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseState;", "", "<init>", "(Ljava/lang/String;I)V", "CURRENT", "LOCKED", "COMPLETED", "AVAILABLE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarExerciseState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarExerciseState[] $VALUES;
    public static final GrammarExerciseState CURRENT = new GrammarExerciseState("CURRENT", 0);
    public static final GrammarExerciseState LOCKED = new GrammarExerciseState("LOCKED", 1);
    public static final GrammarExerciseState COMPLETED = new GrammarExerciseState("COMPLETED", 2);
    public static final GrammarExerciseState AVAILABLE = new GrammarExerciseState("AVAILABLE", 3);

    private static final /* synthetic */ GrammarExerciseState[] $values() {
        return new GrammarExerciseState[]{CURRENT, LOCKED, COMPLETED, AVAILABLE};
    }

    public static EnumEntries<GrammarExerciseState> getEntries() {
        return $ENTRIES;
    }

    public static GrammarExerciseState valueOf(String str) {
        return (GrammarExerciseState) Enum.valueOf(GrammarExerciseState.class, str);
    }

    public static GrammarExerciseState[] values() {
        return (GrammarExerciseState[]) $VALUES.clone();
    }

    private GrammarExerciseState(String str, int i) {
    }

    static {
        GrammarExerciseState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

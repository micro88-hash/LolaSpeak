package com.lolaspeak.lolaspeak.networking.model.grammar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarExerciseType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "", "<init>", "(Ljava/lang/String;I)V", "TOPIC", "SPEAKING", "THEORY", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarExerciseType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarExerciseType[] $VALUES;
    public static final GrammarExerciseType TOPIC = new GrammarExerciseType("TOPIC", 0);
    public static final GrammarExerciseType SPEAKING = new GrammarExerciseType("SPEAKING", 1);
    public static final GrammarExerciseType THEORY = new GrammarExerciseType("THEORY", 2);

    private static final /* synthetic */ GrammarExerciseType[] $values() {
        return new GrammarExerciseType[]{TOPIC, SPEAKING, THEORY};
    }

    public static EnumEntries<GrammarExerciseType> getEntries() {
        return $ENTRIES;
    }

    public static GrammarExerciseType valueOf(String str) {
        return (GrammarExerciseType) Enum.valueOf(GrammarExerciseType.class, str);
    }

    public static GrammarExerciseType[] values() {
        return (GrammarExerciseType[]) $VALUES.clone();
    }

    private GrammarExerciseType(String str, int i) {
    }

    static {
        GrammarExerciseType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

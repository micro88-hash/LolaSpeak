package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarExerciseSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "", "<init>", "(Ljava/lang/String;I)V", "TAB", "NEXT", "SPEAKING", "EXERCISES", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarExerciseSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarExerciseSource[] $VALUES;
    public static final GrammarExerciseSource TAB = new GrammarExerciseSource("TAB", 0);
    public static final GrammarExerciseSource NEXT = new GrammarExerciseSource("NEXT", 1);
    public static final GrammarExerciseSource SPEAKING = new GrammarExerciseSource("SPEAKING", 2);
    public static final GrammarExerciseSource EXERCISES = new GrammarExerciseSource("EXERCISES", 3);

    private static final /* synthetic */ GrammarExerciseSource[] $values() {
        return new GrammarExerciseSource[]{TAB, NEXT, SPEAKING, EXERCISES};
    }

    public static EnumEntries<GrammarExerciseSource> getEntries() {
        return $ENTRIES;
    }

    public static GrammarExerciseSource valueOf(String str) {
        return (GrammarExerciseSource) Enum.valueOf(GrammarExerciseSource.class, str);
    }

    public static GrammarExerciseSource[] values() {
        return (GrammarExerciseSource[]) $VALUES.clone();
    }

    private GrammarExerciseSource(String str, int i) {
    }

    static {
        GrammarExerciseSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.modules.pronunciation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PronunciationState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationState;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL", "STOPPED", "RECORDING", "RECOGNITION", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PronunciationState[] $VALUES;
    public static final PronunciationState INITIAL = new PronunciationState("INITIAL", 0);
    public static final PronunciationState STOPPED = new PronunciationState("STOPPED", 1);
    public static final PronunciationState RECORDING = new PronunciationState("RECORDING", 2);
    public static final PronunciationState RECOGNITION = new PronunciationState("RECOGNITION", 3);

    private static final /* synthetic */ PronunciationState[] $values() {
        return new PronunciationState[]{INITIAL, STOPPED, RECORDING, RECOGNITION};
    }

    public static EnumEntries<PronunciationState> getEntries() {
        return $ENTRIES;
    }

    public static PronunciationState valueOf(String str) {
        return (PronunciationState) Enum.valueOf(PronunciationState.class, str);
    }

    public static PronunciationState[] values() {
        return (PronunciationState[]) $VALUES.clone();
    }

    private PronunciationState(String str, int i) {
    }

    static {
        PronunciationState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

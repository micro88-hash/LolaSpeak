package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FreeSpeakingProgramItemState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItemState;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "CURRENT", "FUTURE", "LOCKED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingProgramItemState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FreeSpeakingProgramItemState[] $VALUES;
    public static final FreeSpeakingProgramItemState NORMAL = new FreeSpeakingProgramItemState("NORMAL", 0);
    public static final FreeSpeakingProgramItemState CURRENT = new FreeSpeakingProgramItemState("CURRENT", 1);
    public static final FreeSpeakingProgramItemState FUTURE = new FreeSpeakingProgramItemState("FUTURE", 2);
    public static final FreeSpeakingProgramItemState LOCKED = new FreeSpeakingProgramItemState("LOCKED", 3);

    private static final /* synthetic */ FreeSpeakingProgramItemState[] $values() {
        return new FreeSpeakingProgramItemState[]{NORMAL, CURRENT, FUTURE, LOCKED};
    }

    public static EnumEntries<FreeSpeakingProgramItemState> getEntries() {
        return $ENTRIES;
    }

    public static FreeSpeakingProgramItemState valueOf(String str) {
        return (FreeSpeakingProgramItemState) Enum.valueOf(FreeSpeakingProgramItemState.class, str);
    }

    public static FreeSpeakingProgramItemState[] values() {
        return (FreeSpeakingProgramItemState[]) $VALUES.clone();
    }

    private FreeSpeakingProgramItemState(String str, int i) {
    }

    static {
        FreeSpeakingProgramItemState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

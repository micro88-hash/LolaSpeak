package com.lolaspeak.lolaspeak.modules.reward.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RewardScreenType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/model/RewardScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "CORRECT_WORDS_SCORE", "FLUENCY_INTONATION_SCORE", "INITIAL_PRONUNCIATION_SCORE", "UPDATED_PRONUNCIATION_SCORE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardScreenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RewardScreenType[] $VALUES;
    public static final RewardScreenType CORRECT_WORDS_SCORE = new RewardScreenType("CORRECT_WORDS_SCORE", 0);
    public static final RewardScreenType FLUENCY_INTONATION_SCORE = new RewardScreenType("FLUENCY_INTONATION_SCORE", 1);
    public static final RewardScreenType INITIAL_PRONUNCIATION_SCORE = new RewardScreenType("INITIAL_PRONUNCIATION_SCORE", 2);
    public static final RewardScreenType UPDATED_PRONUNCIATION_SCORE = new RewardScreenType("UPDATED_PRONUNCIATION_SCORE", 3);

    private static final /* synthetic */ RewardScreenType[] $values() {
        return new RewardScreenType[]{CORRECT_WORDS_SCORE, FLUENCY_INTONATION_SCORE, INITIAL_PRONUNCIATION_SCORE, UPDATED_PRONUNCIATION_SCORE};
    }

    public static EnumEntries<RewardScreenType> getEntries() {
        return $ENTRIES;
    }

    public static RewardScreenType valueOf(String str) {
        return (RewardScreenType) Enum.valueOf(RewardScreenType.class, str);
    }

    public static RewardScreenType[] values() {
        return (RewardScreenType[]) $VALUES.clone();
    }

    private RewardScreenType(String str, int i) {
    }

    static {
        RewardScreenType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

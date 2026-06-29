package com.lolaspeak.lolaspeak.modules.unitcompleted.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UnitCompletedPageType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPageType;", "", "<init>", "(Ljava/lang/String;I)V", "UNIT_COMPLETED", "SECTION_COMPLETED", "EARNED_AWARD", "AWARDS_IN_PROGRESS", "LEADERBOARD", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UnitCompletedPageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnitCompletedPageType[] $VALUES;
    public static final UnitCompletedPageType UNIT_COMPLETED = new UnitCompletedPageType("UNIT_COMPLETED", 0);
    public static final UnitCompletedPageType SECTION_COMPLETED = new UnitCompletedPageType("SECTION_COMPLETED", 1);
    public static final UnitCompletedPageType EARNED_AWARD = new UnitCompletedPageType("EARNED_AWARD", 2);
    public static final UnitCompletedPageType AWARDS_IN_PROGRESS = new UnitCompletedPageType("AWARDS_IN_PROGRESS", 3);
    public static final UnitCompletedPageType LEADERBOARD = new UnitCompletedPageType("LEADERBOARD", 4);

    private static final /* synthetic */ UnitCompletedPageType[] $values() {
        return new UnitCompletedPageType[]{UNIT_COMPLETED, SECTION_COMPLETED, EARNED_AWARD, AWARDS_IN_PROGRESS, LEADERBOARD};
    }

    public static EnumEntries<UnitCompletedPageType> getEntries() {
        return $ENTRIES;
    }

    public static UnitCompletedPageType valueOf(String str) {
        return (UnitCompletedPageType) Enum.valueOf(UnitCompletedPageType.class, str);
    }

    public static UnitCompletedPageType[] values() {
        return (UnitCompletedPageType[]) $VALUES.clone();
    }

    private UnitCompletedPageType(String str, int i) {
    }

    static {
        UnitCompletedPageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

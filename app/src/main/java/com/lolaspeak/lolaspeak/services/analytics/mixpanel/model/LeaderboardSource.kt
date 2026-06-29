package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LeaderboardSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/LeaderboardSource;", "", "<init>", "(Ljava/lang/String;I)V", "JOURNEY_HEADER", "JOURNEY_ITEM_2", "PROFILE", "JOIN", "UNIT_COMPLETED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LeaderboardSource[] $VALUES;
    public static final LeaderboardSource JOURNEY_HEADER = new LeaderboardSource("JOURNEY_HEADER", 0);
    public static final LeaderboardSource JOURNEY_ITEM_2 = new LeaderboardSource("JOURNEY_ITEM_2", 1);
    public static final LeaderboardSource PROFILE = new LeaderboardSource("PROFILE", 2);
    public static final LeaderboardSource JOIN = new LeaderboardSource("JOIN", 3);
    public static final LeaderboardSource UNIT_COMPLETED = new LeaderboardSource("UNIT_COMPLETED", 4);

    private static final /* synthetic */ LeaderboardSource[] $values() {
        return new LeaderboardSource[]{JOURNEY_HEADER, JOURNEY_ITEM_2, PROFILE, JOIN, UNIT_COMPLETED};
    }

    public static EnumEntries<LeaderboardSource> getEntries() {
        return $ENTRIES;
    }

    public static LeaderboardSource valueOf(String str) {
        return (LeaderboardSource) Enum.valueOf(LeaderboardSource.class, str);
    }

    public static LeaderboardSource[] values() {
        return (LeaderboardSource[]) $VALUES.clone();
    }

    private LeaderboardSource(String str, int i) {
    }

    static {
        LeaderboardSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

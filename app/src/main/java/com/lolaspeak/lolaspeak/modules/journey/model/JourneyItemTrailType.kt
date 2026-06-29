package com.lolaspeak.lolaspeak.modules.journey.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JourneyItemTrailType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemTrailType;", "", "<init>", "(Ljava/lang/String;I)V", "STRAIGHT", "TO_LEFT", "TO_RIGHT", "NONE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyItemTrailType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JourneyItemTrailType[] $VALUES;
    public static final JourneyItemTrailType STRAIGHT = new JourneyItemTrailType("STRAIGHT", 0);
    public static final JourneyItemTrailType TO_LEFT = new JourneyItemTrailType("TO_LEFT", 1);
    public static final JourneyItemTrailType TO_RIGHT = new JourneyItemTrailType("TO_RIGHT", 2);
    public static final JourneyItemTrailType NONE = new JourneyItemTrailType("NONE", 3);

    private static final /* synthetic */ JourneyItemTrailType[] $values() {
        return new JourneyItemTrailType[]{STRAIGHT, TO_LEFT, TO_RIGHT, NONE};
    }

    public static EnumEntries<JourneyItemTrailType> getEntries() {
        return $ENTRIES;
    }

    public static JourneyItemTrailType valueOf(String str) {
        return (JourneyItemTrailType) Enum.valueOf(JourneyItemTrailType.class, str);
    }

    public static JourneyItemTrailType[] values() {
        return (JourneyItemTrailType[]) $VALUES.clone();
    }

    private JourneyItemTrailType(String str, int i) {
    }

    static {
        JourneyItemTrailType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

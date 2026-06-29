package com.lolaspeak.lolaspeak.modules.journey.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JourneyFlowType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowType;", "", "<init>", "(Ljava/lang/String;I)V", "V2", "V3", "UNDEFINED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyFlowType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JourneyFlowType[] $VALUES;
    public static final JourneyFlowType V2 = new JourneyFlowType("V2", 0);
    public static final JourneyFlowType V3 = new JourneyFlowType("V3", 1);
    public static final JourneyFlowType UNDEFINED = new JourneyFlowType("UNDEFINED", 2);

    private static final /* synthetic */ JourneyFlowType[] $values() {
        return new JourneyFlowType[]{V2, V3, UNDEFINED};
    }

    public static EnumEntries<JourneyFlowType> getEntries() {
        return $ENTRIES;
    }

    public static JourneyFlowType valueOf(String str) {
        return (JourneyFlowType) Enum.valueOf(JourneyFlowType.class, str);
    }

    public static JourneyFlowType[] values() {
        return (JourneyFlowType[]) $VALUES.clone();
    }

    private JourneyFlowType(String str, int i) {
    }

    static {
        JourneyFlowType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

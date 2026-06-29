package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JourneySectionType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/JourneySectionType;", "", "<init>", "(Ljava/lang/String;I)V", "OLD", "CURRENT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JourneySectionType[] $VALUES;
    public static final JourneySectionType OLD = new JourneySectionType("OLD", 0);
    public static final JourneySectionType CURRENT = new JourneySectionType("CURRENT", 1);

    private static final /* synthetic */ JourneySectionType[] $values() {
        return new JourneySectionType[]{OLD, CURRENT};
    }

    public static EnumEntries<JourneySectionType> getEntries() {
        return $ENTRIES;
    }

    public static JourneySectionType valueOf(String str) {
        return (JourneySectionType) Enum.valueOf(JourneySectionType.class, str);
    }

    public static JourneySectionType[] values() {
        return (JourneySectionType[]) $VALUES.clone();
    }

    private JourneySectionType(String str, int i) {
    }

    static {
        JourneySectionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WidgetAppOpenedSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WidgetAppOpenedSource;", "", "<init>", "(Ljava/lang/String;I)V", "STREAK", "PRACTICE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WidgetAppOpenedSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WidgetAppOpenedSource[] $VALUES;
    public static final WidgetAppOpenedSource STREAK = new WidgetAppOpenedSource("STREAK", 0);
    public static final WidgetAppOpenedSource PRACTICE = new WidgetAppOpenedSource("PRACTICE", 1);

    private static final /* synthetic */ WidgetAppOpenedSource[] $values() {
        return new WidgetAppOpenedSource[]{STREAK, PRACTICE};
    }

    public static EnumEntries<WidgetAppOpenedSource> getEntries() {
        return $ENTRIES;
    }

    public static WidgetAppOpenedSource valueOf(String str) {
        return (WidgetAppOpenedSource) Enum.valueOf(WidgetAppOpenedSource.class, str);
    }

    public static WidgetAppOpenedSource[] values() {
        return (WidgetAppOpenedSource[]) $VALUES.clone();
    }

    private WidgetAppOpenedSource(String str, int i) {
    }

    static {
        WidgetAppOpenedSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

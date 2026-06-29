package com.lolaspeak.lolaspeak.modules.tips.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TipsSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "", "<init>", "(Ljava/lang/String;I)V", "EPISODE_TIPS", "TIP", "JOURNEY_VIDEO", "INBOX_VIDEO", "WATCH_VIDEO", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TipsSource[] $VALUES;
    public static final TipsSource EPISODE_TIPS = new TipsSource("EPISODE_TIPS", 0);
    public static final TipsSource TIP = new TipsSource("TIP", 1);
    public static final TipsSource JOURNEY_VIDEO = new TipsSource("JOURNEY_VIDEO", 2);
    public static final TipsSource INBOX_VIDEO = new TipsSource("INBOX_VIDEO", 3);
    public static final TipsSource WATCH_VIDEO = new TipsSource("WATCH_VIDEO", 4);

    private static final /* synthetic */ TipsSource[] $values() {
        return new TipsSource[]{EPISODE_TIPS, TIP, JOURNEY_VIDEO, INBOX_VIDEO, WATCH_VIDEO};
    }

    public static EnumEntries<TipsSource> getEntries() {
        return $ENTRIES;
    }

    public static TipsSource valueOf(String str) {
        return (TipsSource) Enum.valueOf(TipsSource.class, str);
    }

    public static TipsSource[] values() {
        return (TipsSource[]) $VALUES.clone();
    }

    private TipsSource(String str, int i) {
    }

    static {
        TipsSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

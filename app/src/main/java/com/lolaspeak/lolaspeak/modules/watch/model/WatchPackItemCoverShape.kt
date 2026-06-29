package com.lolaspeak.lolaspeak.modules.watch.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WatchPackItemCoverShape.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "", "<init>", "(Ljava/lang/String;I)V", "ROUND", "SQUARE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchPackItemCoverShape {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchPackItemCoverShape[] $VALUES;
    public static final WatchPackItemCoverShape ROUND = new WatchPackItemCoverShape("ROUND", 0);
    public static final WatchPackItemCoverShape SQUARE = new WatchPackItemCoverShape("SQUARE", 1);

    private static final /* synthetic */ WatchPackItemCoverShape[] $values() {
        return new WatchPackItemCoverShape[]{ROUND, SQUARE};
    }

    public static EnumEntries<WatchPackItemCoverShape> getEntries() {
        return $ENTRIES;
    }

    public static WatchPackItemCoverShape valueOf(String str) {
        return (WatchPackItemCoverShape) Enum.valueOf(WatchPackItemCoverShape.class, str);
    }

    public static WatchPackItemCoverShape[] values() {
        return (WatchPackItemCoverShape[]) $VALUES.clone();
    }

    private WatchPackItemCoverShape(String str, int i) {
    }

    static {
        WatchPackItemCoverShape[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

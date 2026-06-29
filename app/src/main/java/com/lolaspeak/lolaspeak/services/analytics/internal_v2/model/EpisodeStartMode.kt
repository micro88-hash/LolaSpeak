package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EpisodeStartMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EpisodeStartMode;", "", "<init>", "(Ljava/lang/String;I)V", "ACTION", "PRACTICE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeStartMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EpisodeStartMode[] $VALUES;
    public static final EpisodeStartMode ACTION = new EpisodeStartMode(ShareConstants.ACTION, 0);
    public static final EpisodeStartMode PRACTICE = new EpisodeStartMode("PRACTICE", 1);

    private static final /* synthetic */ EpisodeStartMode[] $values() {
        return new EpisodeStartMode[]{ACTION, PRACTICE};
    }

    public static EnumEntries<EpisodeStartMode> getEntries() {
        return $ENTRIES;
    }

    public static EpisodeStartMode valueOf(String str) {
        return (EpisodeStartMode) Enum.valueOf(EpisodeStartMode.class, str);
    }

    public static EpisodeStartMode[] values() {
        return (EpisodeStartMode[]) $VALUES.clone();
    }

    private EpisodeStartMode(String str, int i) {
    }

    static {
        EpisodeStartMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

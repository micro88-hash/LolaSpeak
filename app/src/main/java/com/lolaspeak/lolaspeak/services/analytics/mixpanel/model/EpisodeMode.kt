package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EpisodeMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/EpisodeMode;", "", "<init>", "(Ljava/lang/String;I)V", "PRACTICE", "ACTION", "UNKNOWN", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EpisodeMode[] $VALUES;
    public static final EpisodeMode PRACTICE = new EpisodeMode("PRACTICE", 0);
    public static final EpisodeMode ACTION = new EpisodeMode(ShareConstants.ACTION, 1);
    public static final EpisodeMode UNKNOWN = new EpisodeMode("UNKNOWN", 2);

    private static final /* synthetic */ EpisodeMode[] $values() {
        return new EpisodeMode[]{PRACTICE, ACTION, UNKNOWN};
    }

    public static EnumEntries<EpisodeMode> getEntries() {
        return $ENTRIES;
    }

    public static EpisodeMode valueOf(String str) {
        return (EpisodeMode) Enum.valueOf(EpisodeMode.class, str);
    }

    public static EpisodeMode[] values() {
        return (EpisodeMode[]) $VALUES.clone();
    }

    private EpisodeMode(String str, int i) {
    }

    static {
        EpisodeMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PracticeRateSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;", "", "<init>", "(Ljava/lang/String;I)V", "JOURNEY", "WORDS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PracticeRateSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PracticeRateSource[] $VALUES;
    public static final PracticeRateSource JOURNEY = new PracticeRateSource("JOURNEY", 0);
    public static final PracticeRateSource WORDS = new PracticeRateSource(JourneyWordsProgressRequest.TYPE_WORDS, 1);

    private static final /* synthetic */ PracticeRateSource[] $values() {
        return new PracticeRateSource[]{JOURNEY, WORDS};
    }

    public static EnumEntries<PracticeRateSource> getEntries() {
        return $ENTRIES;
    }

    public static PracticeRateSource valueOf(String str) {
        return (PracticeRateSource) Enum.valueOf(PracticeRateSource.class, str);
    }

    public static PracticeRateSource[] values() {
        return (PracticeRateSource[]) $VALUES.clone();
    }

    private PracticeRateSource(String str, int i) {
    }

    static {
        PracticeRateSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

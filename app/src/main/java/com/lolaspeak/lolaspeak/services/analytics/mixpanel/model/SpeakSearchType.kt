package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SpeakSearchType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SpeakSearchType;", "", "<init>", "(Ljava/lang/String;I)V", "AI_SPEAKING", "PRONUNCIATION", "GRAMMAR_SPEAKING", "GRAMMAR_EXERCISE", "WORDS", "UNKNOWN", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakSearchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpeakSearchType[] $VALUES;
    public static final SpeakSearchType AI_SPEAKING = new SpeakSearchType("AI_SPEAKING", 0);
    public static final SpeakSearchType PRONUNCIATION = new SpeakSearchType("PRONUNCIATION", 1);
    public static final SpeakSearchType GRAMMAR_SPEAKING = new SpeakSearchType("GRAMMAR_SPEAKING", 2);
    public static final SpeakSearchType GRAMMAR_EXERCISE = new SpeakSearchType("GRAMMAR_EXERCISE", 3);
    public static final SpeakSearchType WORDS = new SpeakSearchType(JourneyWordsProgressRequest.TYPE_WORDS, 4);
    public static final SpeakSearchType UNKNOWN = new SpeakSearchType("UNKNOWN", 5);

    private static final /* synthetic */ SpeakSearchType[] $values() {
        return new SpeakSearchType[]{AI_SPEAKING, PRONUNCIATION, GRAMMAR_SPEAKING, GRAMMAR_EXERCISE, WORDS, UNKNOWN};
    }

    public static EnumEntries<SpeakSearchType> getEntries() {
        return $ENTRIES;
    }

    public static SpeakSearchType valueOf(String str) {
        return (SpeakSearchType) Enum.valueOf(SpeakSearchType.class, str);
    }

    public static SpeakSearchType[] values() {
        return (SpeakSearchType[]) $VALUES.clone();
    }

    private SpeakSearchType(String str, int i) {
    }

    static {
        SpeakSearchType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WordsStartSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "LEARNED", "IN_PROGRESS", "FAVORITES", "CUSTOM_COLLECTION", "TOPIC", "JOURNEY", "GRAMMAR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsStartSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WordsStartSource[] $VALUES;
    public static final WordsStartSource NEW = new WordsStartSource("NEW", 0);
    public static final WordsStartSource LEARNED = new WordsStartSource("LEARNED", 1);
    public static final WordsStartSource IN_PROGRESS = new WordsStartSource("IN_PROGRESS", 2);
    public static final WordsStartSource FAVORITES = new WordsStartSource("FAVORITES", 3);
    public static final WordsStartSource CUSTOM_COLLECTION = new WordsStartSource("CUSTOM_COLLECTION", 4);
    public static final WordsStartSource TOPIC = new WordsStartSource("TOPIC", 5);
    public static final WordsStartSource JOURNEY = new WordsStartSource("JOURNEY", 6);
    public static final WordsStartSource GRAMMAR = new WordsStartSource("GRAMMAR", 7);

    private static final /* synthetic */ WordsStartSource[] $values() {
        return new WordsStartSource[]{NEW, LEARNED, IN_PROGRESS, FAVORITES, CUSTOM_COLLECTION, TOPIC, JOURNEY, GRAMMAR};
    }

    public static EnumEntries<WordsStartSource> getEntries() {
        return $ENTRIES;
    }

    public static WordsStartSource valueOf(String str) {
        return (WordsStartSource) Enum.valueOf(WordsStartSource.class, str);
    }

    public static WordsStartSource[] values() {
        return (WordsStartSource[]) $VALUES.clone();
    }

    private WordsStartSource(String str, int i) {
    }

    static {
        WordsStartSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

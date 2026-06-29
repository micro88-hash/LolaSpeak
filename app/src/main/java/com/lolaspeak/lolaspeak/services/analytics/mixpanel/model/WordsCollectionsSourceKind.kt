package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WordsCollectionsSourceKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WordsCollectionsSourceKind;", "", "<init>", "(Ljava/lang/String;I)V", "WORDS_HEADER", "WORDS_COLLECTIONS_SECTION", "FAVORITES", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionsSourceKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WordsCollectionsSourceKind[] $VALUES;
    public static final WordsCollectionsSourceKind WORDS_HEADER = new WordsCollectionsSourceKind("WORDS_HEADER", 0);
    public static final WordsCollectionsSourceKind WORDS_COLLECTIONS_SECTION = new WordsCollectionsSourceKind("WORDS_COLLECTIONS_SECTION", 1);
    public static final WordsCollectionsSourceKind FAVORITES = new WordsCollectionsSourceKind("FAVORITES", 2);

    private static final /* synthetic */ WordsCollectionsSourceKind[] $values() {
        return new WordsCollectionsSourceKind[]{WORDS_HEADER, WORDS_COLLECTIONS_SECTION, FAVORITES};
    }

    public static EnumEntries<WordsCollectionsSourceKind> getEntries() {
        return $ENTRIES;
    }

    public static WordsCollectionsSourceKind valueOf(String str) {
        return (WordsCollectionsSourceKind) Enum.valueOf(WordsCollectionsSourceKind.class, str);
    }

    public static WordsCollectionsSourceKind[] values() {
        return (WordsCollectionsSourceKind[]) $VALUES.clone();
    }

    private WordsCollectionsSourceKind(String str, int i) {
    }

    static {
        WordsCollectionsSourceKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

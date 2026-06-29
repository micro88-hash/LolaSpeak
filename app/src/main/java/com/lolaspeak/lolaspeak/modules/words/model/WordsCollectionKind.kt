package com.lolaspeak.lolaspeak.modules.words.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WordsCollectionKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "IN_PROGRESS", "PACKS", "FAVORITES", "USER_PACKS", "DEFAULT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WordsCollectionKind[] $VALUES;
    public static final WordsCollectionKind COMPLETED = new WordsCollectionKind("COMPLETED", 0);
    public static final WordsCollectionKind IN_PROGRESS = new WordsCollectionKind("IN_PROGRESS", 1);
    public static final WordsCollectionKind PACKS = new WordsCollectionKind("PACKS", 2);
    public static final WordsCollectionKind FAVORITES = new WordsCollectionKind("FAVORITES", 3);
    public static final WordsCollectionKind USER_PACKS = new WordsCollectionKind("USER_PACKS", 4);
    public static final WordsCollectionKind DEFAULT = new WordsCollectionKind("DEFAULT", 5);

    private static final /* synthetic */ WordsCollectionKind[] $values() {
        return new WordsCollectionKind[]{COMPLETED, IN_PROGRESS, PACKS, FAVORITES, USER_PACKS, DEFAULT};
    }

    public static EnumEntries<WordsCollectionKind> getEntries() {
        return $ENTRIES;
    }

    public static WordsCollectionKind valueOf(String str) {
        return (WordsCollectionKind) Enum.valueOf(WordsCollectionKind.class, str);
    }

    public static WordsCollectionKind[] values() {
        return (WordsCollectionKind[]) $VALUES.clone();
    }

    private WordsCollectionKind(String str, int i) {
    }

    static {
        WordsCollectionKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

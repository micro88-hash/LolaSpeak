package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WordsPracticeItemKind.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind;", "", "descriptionRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescriptionRes", "()I", "TRANSLATE_SINGLE_CHOICE", "LISTEN_SINGLE_CHOICE", "FILL_IN_BLANKS", "TRANSLATE_PUZZLE", "LISTEN_PUZZLE", "TRANSLATE_PAIRS", "LISTEN_PAIRS", "READ_SPEAK", "TRANSLATE_SPEAK", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeItemKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WordsPracticeItemKind[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int descriptionRes;
    public static final WordsPracticeItemKind TRANSLATE_SINGLE_CHOICE = new WordsPracticeItemKind("TRANSLATE_SINGLE_CHOICE", 0, R.string.screen_unspeakable_modes_translate_single_choice_title);
    public static final WordsPracticeItemKind LISTEN_SINGLE_CHOICE = new WordsPracticeItemKind("LISTEN_SINGLE_CHOICE", 1, R.string.screen_unspeakable_modes_listen_single_choice_title);
    public static final WordsPracticeItemKind FILL_IN_BLANKS = new WordsPracticeItemKind("FILL_IN_BLANKS", 2, R.string.screen_unspeakable_modes_fill_in_blanks_title);
    public static final WordsPracticeItemKind TRANSLATE_PUZZLE = new WordsPracticeItemKind("TRANSLATE_PUZZLE", 3, R.string.screen_unspeakable_modes_translate_puzzle_title);
    public static final WordsPracticeItemKind LISTEN_PUZZLE = new WordsPracticeItemKind("LISTEN_PUZZLE", 4, R.string.screen_unspeakable_modes_listen_puzzle_title);
    public static final WordsPracticeItemKind TRANSLATE_PAIRS = new WordsPracticeItemKind("TRANSLATE_PAIRS", 5, R.string.screen_unspeakable_modes_translate_pairs_title);
    public static final WordsPracticeItemKind LISTEN_PAIRS = new WordsPracticeItemKind("LISTEN_PAIRS", 6, R.string.screen_unspeakable_modes_translate_pairs_title);
    public static final WordsPracticeItemKind READ_SPEAK = new WordsPracticeItemKind("READ_SPEAK", 7, R.string.words_practice_header_read_and_speak);
    public static final WordsPracticeItemKind TRANSLATE_SPEAK = new WordsPracticeItemKind("TRANSLATE_SPEAK", 8, R.string.words_practice_header_translate_and_speak);

    private static final /* synthetic */ WordsPracticeItemKind[] $values() {
        return new WordsPracticeItemKind[]{TRANSLATE_SINGLE_CHOICE, LISTEN_SINGLE_CHOICE, FILL_IN_BLANKS, TRANSLATE_PUZZLE, LISTEN_PUZZLE, TRANSLATE_PAIRS, LISTEN_PAIRS, READ_SPEAK, TRANSLATE_SPEAK};
    }

    public static EnumEntries<WordsPracticeItemKind> getEntries() {
        return $ENTRIES;
    }

    public static WordsPracticeItemKind valueOf(String str) {
        return (WordsPracticeItemKind) Enum.valueOf(WordsPracticeItemKind.class, str);
    }

    public static WordsPracticeItemKind[] values() {
        return (WordsPracticeItemKind[]) $VALUES.clone();
    }

    private WordsPracticeItemKind(String str, int i, int i2) {
        this.descriptionRes = i2;
    }

    public final int getDescriptionRes() {
        return this.descriptionRes;
    }

    static {
        WordsPracticeItemKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: WordsPracticeItemKind.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WordsPracticeItemKind parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2024759257:
                    if (value.equals("TRANSLATE_SINGLE_CHOICE")) {
                        return WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE;
                    }
                    return null;
                case -295567811:
                    if (value.equals("FILL_IN_BLANKS")) {
                        return WordsPracticeItemKind.FILL_IN_BLANKS;
                    }
                    return null;
                case 743787112:
                    if (value.equals("TRANSLATE_PAIRS")) {
                        return WordsPracticeItemKind.TRANSLATE_PAIRS;
                    }
                    return null;
                case 747000161:
                    if (value.equals("TRANSLATE_SPEAK")) {
                        return WordsPracticeItemKind.TRANSLATE_SPEAK;
                    }
                    return null;
                case 983990710:
                    if (value.equals("LISTEN_PUZZLE")) {
                        return WordsPracticeItemKind.LISTEN_PUZZLE;
                    }
                    return null;
                case 1243591625:
                    if (value.equals("READ_SPEAK")) {
                        return WordsPracticeItemKind.READ_SPEAK;
                    }
                    return null;
                case 1530274048:
                    if (value.equals("LISTEN_SINGLE_CHOICE")) {
                        return WordsPracticeItemKind.LISTEN_SINGLE_CHOICE;
                    }
                    return null;
                case 1555149889:
                    if (value.equals("LISTEN_PAIRS")) {
                        return WordsPracticeItemKind.LISTEN_PAIRS;
                    }
                    return null;
                case 1601548399:
                    if (value.equals("TRANSLATE_PUZZLE")) {
                        return WordsPracticeItemKind.TRANSLATE_PUZZLE;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}

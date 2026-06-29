package com.lolaspeak.lolaspeak.modules.languagetest.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VocabularyTestWordsLevel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "", "titleRes", "", "<init>", "(Ljava/lang/String;II)V", "getTitleRes", "()I", "A1_A2", "B1_B2", "C1_C2", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class VocabularyTestWordsLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VocabularyTestWordsLevel[] $VALUES;
    public static final VocabularyTestWordsLevel A1_A2 = new VocabularyTestWordsLevel("A1_A2", 0, R.string.words_test_select_screen_subtitle_beginner);
    public static final VocabularyTestWordsLevel B1_B2 = new VocabularyTestWordsLevel("B1_B2", 1, R.string.words_test_select_screen_subtitle_intermediate);
    public static final VocabularyTestWordsLevel C1_C2 = new VocabularyTestWordsLevel("C1_C2", 2, R.string.words_test_select_screen_subtitle_advanced);
    private final int titleRes;

    private static final /* synthetic */ VocabularyTestWordsLevel[] $values() {
        return new VocabularyTestWordsLevel[]{A1_A2, B1_B2, C1_C2};
    }

    public static EnumEntries<VocabularyTestWordsLevel> getEntries() {
        return $ENTRIES;
    }

    public static VocabularyTestWordsLevel valueOf(String str) {
        return (VocabularyTestWordsLevel) Enum.valueOf(VocabularyTestWordsLevel.class, str);
    }

    public static VocabularyTestWordsLevel[] values() {
        return (VocabularyTestWordsLevel[]) $VALUES.clone();
    }

    private VocabularyTestWordsLevel(String str, int i, int i2) {
        this.titleRes = i2;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    static {
        VocabularyTestWordsLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

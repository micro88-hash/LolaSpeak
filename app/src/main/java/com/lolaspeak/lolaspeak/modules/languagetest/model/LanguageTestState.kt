package com.lolaspeak.lolaspeak.modules.languagetest.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LanguageTestState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestState;", "", "<init>", "(Ljava/lang/String;I)V", "VOCABULARY_TEST", "VOCABULARY_RESULT", "GRAMMAR_INVITATION", "GRAMMAR_TEST", "GRAMMAR_RESULT", "LEXICAL_INVITATION", "LEXICAL_TEST", "LEXICAL_RESULT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LanguageTestState[] $VALUES;
    public static final LanguageTestState VOCABULARY_TEST = new LanguageTestState("VOCABULARY_TEST", 0);
    public static final LanguageTestState VOCABULARY_RESULT = new LanguageTestState("VOCABULARY_RESULT", 1);
    public static final LanguageTestState GRAMMAR_INVITATION = new LanguageTestState("GRAMMAR_INVITATION", 2);
    public static final LanguageTestState GRAMMAR_TEST = new LanguageTestState("GRAMMAR_TEST", 3);
    public static final LanguageTestState GRAMMAR_RESULT = new LanguageTestState("GRAMMAR_RESULT", 4);
    public static final LanguageTestState LEXICAL_INVITATION = new LanguageTestState("LEXICAL_INVITATION", 5);
    public static final LanguageTestState LEXICAL_TEST = new LanguageTestState("LEXICAL_TEST", 6);
    public static final LanguageTestState LEXICAL_RESULT = new LanguageTestState("LEXICAL_RESULT", 7);

    private static final /* synthetic */ LanguageTestState[] $values() {
        return new LanguageTestState[]{VOCABULARY_TEST, VOCABULARY_RESULT, GRAMMAR_INVITATION, GRAMMAR_TEST, GRAMMAR_RESULT, LEXICAL_INVITATION, LEXICAL_TEST, LEXICAL_RESULT};
    }

    public static EnumEntries<LanguageTestState> getEntries() {
        return $ENTRIES;
    }

    public static LanguageTestState valueOf(String str) {
        return (LanguageTestState) Enum.valueOf(LanguageTestState.class, str);
    }

    public static LanguageTestState[] values() {
        return (LanguageTestState[]) $VALUES.clone();
    }

    private LanguageTestState(String str, int i) {
    }

    static {
        LanguageTestState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

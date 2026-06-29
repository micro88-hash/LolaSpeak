package com.lolaspeak.lolaspeak.networking.model.grammar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarSpeakingPhraseContentKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContentKind;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingPhraseContentKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarSpeakingPhraseContentKind[] $VALUES;
    public static final GrammarSpeakingPhraseContentKind TEXT = new GrammarSpeakingPhraseContentKind("TEXT", 0);

    private static final /* synthetic */ GrammarSpeakingPhraseContentKind[] $values() {
        return new GrammarSpeakingPhraseContentKind[]{TEXT};
    }

    public static EnumEntries<GrammarSpeakingPhraseContentKind> getEntries() {
        return $ENTRIES;
    }

    public static GrammarSpeakingPhraseContentKind valueOf(String str) {
        return (GrammarSpeakingPhraseContentKind) Enum.valueOf(GrammarSpeakingPhraseContentKind.class, str);
    }

    public static GrammarSpeakingPhraseContentKind[] values() {
        return (GrammarSpeakingPhraseContentKind[]) $VALUES.clone();
    }

    private GrammarSpeakingPhraseContentKind(String str, int i) {
    }

    static {
        GrammarSpeakingPhraseContentKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.modules.grammar.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarHeaderState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "", "<init>", "(Ljava/lang/String;I)V", "COLLAPSED", "EXPANDED", "search", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarHeaderState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarHeaderState[] $VALUES;
    public static final GrammarHeaderState COLLAPSED = new GrammarHeaderState("COLLAPSED", 0);
    public static final GrammarHeaderState EXPANDED = new GrammarHeaderState("EXPANDED", 1);
    public static final GrammarHeaderState SEARCH = new GrammarHeaderState("search", 2);

    private static final /* synthetic */ GrammarHeaderState[] $values() {
        return new GrammarHeaderState[]{COLLAPSED, EXPANDED, SEARCH};
    }

    public static EnumEntries<GrammarHeaderState> getEntries() {
        return $ENTRIES;
    }

    public static GrammarHeaderState valueOf(String str) {
        return (GrammarHeaderState) Enum.valueOf(GrammarHeaderState.class, str);
    }

    public static GrammarHeaderState[] values() {
        return (GrammarHeaderState[]) $VALUES.clone();
    }

    private GrammarHeaderState(String str, int i) {
    }

    static {
        GrammarHeaderState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

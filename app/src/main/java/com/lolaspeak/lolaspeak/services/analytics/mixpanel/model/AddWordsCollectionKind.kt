package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AddWordsCollectionKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/AddWordsCollectionKind;", "", "<init>", "(Ljava/lang/String;I)V", "FAVORITES", "USER_COLLECTION", "WORDS_TAB_INPUT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AddWordsCollectionKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AddWordsCollectionKind[] $VALUES;
    public static final AddWordsCollectionKind FAVORITES = new AddWordsCollectionKind("FAVORITES", 0);
    public static final AddWordsCollectionKind USER_COLLECTION = new AddWordsCollectionKind("USER_COLLECTION", 1);
    public static final AddWordsCollectionKind WORDS_TAB_INPUT = new AddWordsCollectionKind("WORDS_TAB_INPUT", 2);

    private static final /* synthetic */ AddWordsCollectionKind[] $values() {
        return new AddWordsCollectionKind[]{FAVORITES, USER_COLLECTION, WORDS_TAB_INPUT};
    }

    public static EnumEntries<AddWordsCollectionKind> getEntries() {
        return $ENTRIES;
    }

    public static AddWordsCollectionKind valueOf(String str) {
        return (AddWordsCollectionKind) Enum.valueOf(AddWordsCollectionKind.class, str);
    }

    public static AddWordsCollectionKind[] values() {
        return (AddWordsCollectionKind[]) $VALUES.clone();
    }

    private AddWordsCollectionKind(String str, int i) {
    }

    static {
        AddWordsCollectionKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

package com.lolaspeak.lolaspeak.modules.languagetest.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LanguageTestOptionType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOptionType;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE_BUTTON", "NARROW_TEXT_BUTTON", "TALL_TEXT_BUTTON", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestOptionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LanguageTestOptionType[] $VALUES;
    public static final LanguageTestOptionType IMAGE_BUTTON = new LanguageTestOptionType("IMAGE_BUTTON", 0);
    public static final LanguageTestOptionType NARROW_TEXT_BUTTON = new LanguageTestOptionType("NARROW_TEXT_BUTTON", 1);
    public static final LanguageTestOptionType TALL_TEXT_BUTTON = new LanguageTestOptionType("TALL_TEXT_BUTTON", 2);

    private static final /* synthetic */ LanguageTestOptionType[] $values() {
        return new LanguageTestOptionType[]{IMAGE_BUTTON, NARROW_TEXT_BUTTON, TALL_TEXT_BUTTON};
    }

    public static EnumEntries<LanguageTestOptionType> getEntries() {
        return $ENTRIES;
    }

    public static LanguageTestOptionType valueOf(String str) {
        return (LanguageTestOptionType) Enum.valueOf(LanguageTestOptionType.class, str);
    }

    public static LanguageTestOptionType[] values() {
        return (LanguageTestOptionType[]) $VALUES.clone();
    }

    private LanguageTestOptionType(String str, int i) {
    }

    static {
        LanguageTestOptionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

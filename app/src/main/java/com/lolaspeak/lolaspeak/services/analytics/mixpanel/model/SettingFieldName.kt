package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SettingFieldName.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SettingFieldName;", "", "<init>", "(Ljava/lang/String;I)V", "LANGUAGE", "RESTORE", "TERMS", "SUPPORT", "INVITE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingFieldName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SettingFieldName[] $VALUES;
    public static final SettingFieldName LANGUAGE = new SettingFieldName("LANGUAGE", 0);
    public static final SettingFieldName RESTORE = new SettingFieldName("RESTORE", 1);
    public static final SettingFieldName TERMS = new SettingFieldName("TERMS", 2);
    public static final SettingFieldName SUPPORT = new SettingFieldName("SUPPORT", 3);
    public static final SettingFieldName INVITE = new SettingFieldName("INVITE", 4);

    private static final /* synthetic */ SettingFieldName[] $values() {
        return new SettingFieldName[]{LANGUAGE, RESTORE, TERMS, SUPPORT, INVITE};
    }

    public static EnumEntries<SettingFieldName> getEntries() {
        return $ENTRIES;
    }

    public static SettingFieldName valueOf(String str) {
        return (SettingFieldName) Enum.valueOf(SettingFieldName.class, str);
    }

    public static SettingFieldName[] values() {
        return (SettingFieldName[]) $VALUES.clone();
    }

    private SettingFieldName(String str, int i) {
    }

    static {
        SettingFieldName[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

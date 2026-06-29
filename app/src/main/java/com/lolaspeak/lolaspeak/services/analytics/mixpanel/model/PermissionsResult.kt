package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PermissionsResult.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "", "<init>", "(Ljava/lang/String;I)V", "GRANTED", "DENIED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PermissionsResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionsResult[] $VALUES;
    public static final PermissionsResult GRANTED = new PermissionsResult("GRANTED", 0);
    public static final PermissionsResult DENIED = new PermissionsResult("DENIED", 1);

    private static final /* synthetic */ PermissionsResult[] $values() {
        return new PermissionsResult[]{GRANTED, DENIED};
    }

    public static EnumEntries<PermissionsResult> getEntries() {
        return $ENTRIES;
    }

    public static PermissionsResult valueOf(String str) {
        return (PermissionsResult) Enum.valueOf(PermissionsResult.class, str);
    }

    public static PermissionsResult[] values() {
        return (PermissionsResult[]) $VALUES.clone();
    }

    private PermissionsResult(String str, int i) {
    }

    static {
        PermissionsResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

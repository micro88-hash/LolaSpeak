package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatsMessageKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/ChatsMessageKind;", "", "<init>", "(Ljava/lang/String;I)V", "USER_AUDIO", "USER_VIDEO", "PARTNER_VIDEO", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatsMessageKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatsMessageKind[] $VALUES;
    public static final ChatsMessageKind USER_AUDIO = new ChatsMessageKind("USER_AUDIO", 0);
    public static final ChatsMessageKind USER_VIDEO = new ChatsMessageKind("USER_VIDEO", 1);
    public static final ChatsMessageKind PARTNER_VIDEO = new ChatsMessageKind("PARTNER_VIDEO", 2);

    private static final /* synthetic */ ChatsMessageKind[] $values() {
        return new ChatsMessageKind[]{USER_AUDIO, USER_VIDEO, PARTNER_VIDEO};
    }

    public static EnumEntries<ChatsMessageKind> getEntries() {
        return $ENTRIES;
    }

    public static ChatsMessageKind valueOf(String str) {
        return (ChatsMessageKind) Enum.valueOf(ChatsMessageKind.class, str);
    }

    public static ChatsMessageKind[] values() {
        return (ChatsMessageKind[]) $VALUES.clone();
    }

    private ChatsMessageKind(String str, int i) {
    }

    static {
        ChatsMessageKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

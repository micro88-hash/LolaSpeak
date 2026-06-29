package com.lolaspeak.lolaspeak.modules.inbox.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InboxState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/inbox/model/InboxState;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", "NORMAL", "NEW_ITEMS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InboxState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InboxState[] $VALUES;
    public static final InboxState EMPTY = new InboxState("EMPTY", 0);
    public static final InboxState NORMAL = new InboxState("NORMAL", 1);
    public static final InboxState NEW_ITEMS = new InboxState("NEW_ITEMS", 2);

    private static final /* synthetic */ InboxState[] $values() {
        return new InboxState[]{EMPTY, NORMAL, NEW_ITEMS};
    }

    public static EnumEntries<InboxState> getEntries() {
        return $ENTRIES;
    }

    public static InboxState valueOf(String str) {
        return (InboxState) Enum.valueOf(InboxState.class, str);
    }

    public static InboxState[] values() {
        return (InboxState[]) $VALUES.clone();
    }

    private InboxState(String str, int i) {
    }

    static {
        InboxState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

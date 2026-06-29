package com.lolaspeak.lolaspeak.modules.journey.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JourneyItemState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "COMPLETED_LOCKED", "CURRENT", "LOCKED", "FUTURE", "UNDEFINED", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyItemState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JourneyItemState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String ITEM_STATE_COMPLETED = "COMPLETED";
    public static final JourneyItemState COMPLETED = new JourneyItemState(ITEM_STATE_COMPLETED, 0);
    private static final String ITEM_STATE_COMPLETED_LOCKED = "COMPLETED_LOCKED";
    public static final JourneyItemState COMPLETED_LOCKED = new JourneyItemState(ITEM_STATE_COMPLETED_LOCKED, 1);
    private static final String ITEM_STATE_CURRENT = "CURRENT";
    public static final JourneyItemState CURRENT = new JourneyItemState(ITEM_STATE_CURRENT, 2);
    private static final String ITEM_STATE_LOCKED = "LOCKED";
    public static final JourneyItemState LOCKED = new JourneyItemState(ITEM_STATE_LOCKED, 3);
    private static final String ITEM_STATE_FUTURE = "FUTURE";
    public static final JourneyItemState FUTURE = new JourneyItemState(ITEM_STATE_FUTURE, 4);
    public static final JourneyItemState UNDEFINED = new JourneyItemState("UNDEFINED", 5);

    private static final /* synthetic */ JourneyItemState[] $values() {
        return new JourneyItemState[]{COMPLETED, COMPLETED_LOCKED, CURRENT, LOCKED, FUTURE, UNDEFINED};
    }

    public static EnumEntries<JourneyItemState> getEntries() {
        return $ENTRIES;
    }

    public static JourneyItemState valueOf(String str) {
        return (JourneyItemState) Enum.valueOf(JourneyItemState.class, str);
    }

    public static JourneyItemState[] values() {
        return (JourneyItemState[]) $VALUES.clone();
    }

    private JourneyItemState(String str, int i) {
    }

    static {
        JourneyItemState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: JourneyItemState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState$Companion;", "", "<init>", "()V", "ITEM_STATE_COMPLETED", "", "ITEM_STATE_COMPLETED_LOCKED", "ITEM_STATE_CURRENT", "ITEM_STATE_LOCKED", "ITEM_STATE_FUTURE", "parse", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemState;", "itemState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final JourneyItemState parse(String itemState) {
            Intrinsics.checkNotNullParameter(itemState, "itemState");
            switch (itemState.hashCode()) {
                case -2065700962:
                    if (itemState.equals(JourneyItemState.ITEM_STATE_COMPLETED_LOCKED)) {
                        return JourneyItemState.COMPLETED_LOCKED;
                    }
                    break;
                case -2044123382:
                    if (itemState.equals(JourneyItemState.ITEM_STATE_LOCKED)) {
                        return JourneyItemState.LOCKED;
                    }
                    break;
                case 1383663147:
                    if (itemState.equals(JourneyItemState.ITEM_STATE_COMPLETED)) {
                        return JourneyItemState.COMPLETED;
                    }
                    break;
                case 1844922713:
                    if (itemState.equals(JourneyItemState.ITEM_STATE_CURRENT)) {
                        return JourneyItemState.CURRENT;
                    }
                    break;
                case 2085126595:
                    if (itemState.equals(JourneyItemState.ITEM_STATE_FUTURE)) {
                        return JourneyItemState.FUTURE;
                    }
                    break;
            }
            return JourneyItemState.UNDEFINED;
        }
    }
}

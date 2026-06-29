package com.lolaspeak.lolaspeak.modules.main.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TabItemState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "", "<init>", "(Ljava/lang/String;I)V", "JOURNEY", "SPEAK", "WORDS", "GRAMMAR", "WATCH", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TabItemState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabItemState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final TabItemState JOURNEY = new TabItemState("JOURNEY", 0);
    public static final TabItemState SPEAK = new TabItemState("SPEAK", 1);
    public static final TabItemState WORDS = new TabItemState(JourneyWordsProgressRequest.TYPE_WORDS, 2);
    public static final TabItemState GRAMMAR = new TabItemState("GRAMMAR", 3);
    public static final TabItemState WATCH = new TabItemState("WATCH", 4);

    private static final /* synthetic */ TabItemState[] $values() {
        return new TabItemState[]{JOURNEY, SPEAK, WORDS, GRAMMAR, WATCH};
    }

    public static EnumEntries<TabItemState> getEntries() {
        return $ENTRIES;
    }

    public static TabItemState valueOf(String str) {
        return (TabItemState) Enum.valueOf(TabItemState.class, str);
    }

    public static TabItemState[] values() {
        return (TabItemState[]) $VALUES.clone();
    }

    private TabItemState(String str, int i) {
    }

    static {
        TabItemState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: TabItemState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState$Companion;", "", "<init>", "()V", "getByPosition", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "position", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TabItemState getByPosition(int position) {
            if (position == 0) {
                return TabItemState.JOURNEY;
            }
            if (position == 1) {
                return TabItemState.SPEAK;
            }
            if (position == 2) {
                return TabItemState.WORDS;
            }
            if (position == 3) {
                return TabItemState.GRAMMAR;
            }
            if (position == 4) {
                return TabItemState.WATCH;
            }
            return TabItemState.JOURNEY;
        }
    }
}

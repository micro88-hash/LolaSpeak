package com.lolaspeak.lolaspeak.modules.favoritesadd.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectableWordItem.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u0010B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem;", "", "state", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem$State;", "startIndex", "", "endIndex", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem$State;II)V", "getState", "()Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem$State;", "setState", "(Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem$State;)V", "getStartIndex", "()I", "getEndIndex", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SelectableWordItem {
    private final int endIndex;
    private final int startIndex;
    private State state;

    public SelectableWordItem(State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.startIndex = i;
        this.endIndex = i2;
    }

    public /* synthetic */ SelectableWordItem(State state, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(state, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }

    public final State getState() {
        return this.state;
    }

    public final void setState(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SelectableWordItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem$State;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "NORMAL", "SELECTED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State DISABLED = new State("DISABLED", 0);
        public static final State NORMAL = new State("NORMAL", 1);
        public static final State SELECTED = new State("SELECTED", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{DISABLED, NORMAL, SELECTED};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

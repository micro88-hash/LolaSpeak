package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PuzzleTargetWordItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem;", "", "id", "", "text", "", "state", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;)V", "getId", "()I", "getText", "()Ljava/lang/String;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PuzzleTargetWordItem {
    private final int id;
    private final State state;
    private final String text;

    public static /* synthetic */ PuzzleTargetWordItem copy$default(PuzzleTargetWordItem puzzleTargetWordItem, int i, String str, State state, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = puzzleTargetWordItem.id;
        }
        if ((i2 & 2) != 0) {
            str = puzzleTargetWordItem.text;
        }
        if ((i2 & 4) != 0) {
            state = puzzleTargetWordItem.state;
        }
        return puzzleTargetWordItem.copy(i, str, state);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final PuzzleTargetWordItem copy(int id, String text, State state) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        return new PuzzleTargetWordItem(id, text, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PuzzleTargetWordItem)) {
            return false;
        }
        PuzzleTargetWordItem puzzleTargetWordItem = (PuzzleTargetWordItem) other;
        return this.id == puzzleTargetWordItem.id && Intrinsics.areEqual(this.text, puzzleTargetWordItem.text) && this.state == puzzleTargetWordItem.state;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "PuzzleTargetWordItem(id=" + this.id + ", text=" + this.text + ", state=" + this.state + ")";
    }

    public PuzzleTargetWordItem(int i, String text, State state) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.text = text;
        this.state = state;
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ PuzzleTargetWordItem(int i, String str, State state, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? State.NORMAL : state);
    }

    public final State getState() {
        return this.state;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PuzzleTargetWordItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "INCORRECT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State NORMAL = new State("NORMAL", 0);
        public static final State INCORRECT = new State("INCORRECT", 1);

        private static final /* synthetic */ State[] $values() {
            return new State[]{NORMAL, INCORRECT};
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

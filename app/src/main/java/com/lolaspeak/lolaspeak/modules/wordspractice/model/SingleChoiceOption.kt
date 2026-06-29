package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleChoiceOption.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "", "id", "", "word", "", "state", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;", "position", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;I)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;", "getPosition", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SingleChoiceOption {
    private final int id;
    private final int position;
    private final State state;
    private final String word;

    public static /* synthetic */ SingleChoiceOption copy$default(SingleChoiceOption singleChoiceOption, int i, String str, State state, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = singleChoiceOption.id;
        }
        if ((i3 & 2) != 0) {
            str = singleChoiceOption.word;
        }
        if ((i3 & 4) != 0) {
            state = singleChoiceOption.state;
        }
        if ((i3 & 8) != 0) {
            i2 = singleChoiceOption.position;
        }
        return singleChoiceOption.copy(i, str, state, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final SingleChoiceOption copy(int id, String word, State state, int position) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(state, "state");
        return new SingleChoiceOption(id, word, state, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleChoiceOption)) {
            return false;
        }
        SingleChoiceOption singleChoiceOption = (SingleChoiceOption) other;
        return this.id == singleChoiceOption.id && Intrinsics.areEqual(this.word, singleChoiceOption.word) && this.state == singleChoiceOption.state && this.position == singleChoiceOption.position;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "SingleChoiceOption(id=" + this.id + ", word=" + this.word + ", state=" + this.state + ", position=" + this.position + ")";
    }

    public SingleChoiceOption(int i, String word, State state, int i2) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.word = word;
        this.state = state;
        this.position = i2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public /* synthetic */ SingleChoiceOption(int i, String str, State state, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? State.NORMAL : state, (i3 & 8) != 0 ? 0 : i2);
    }

    public final State getState() {
        return this.state;
    }

    public final int getPosition() {
        return this.position;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SingleChoiceOption.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "SELECTED", "SELECTED_PLAYING", "SELECTED_CORRECT_TEXT", "SELECTED_CORRECT_WAVE", "SELECTED_INCORRECT", "CORRECT", "DISABLED_TEXT", "DISABLED_WAVE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State NORMAL = new State("NORMAL", 0);
        public static final State SELECTED = new State("SELECTED", 1);
        public static final State SELECTED_PLAYING = new State("SELECTED_PLAYING", 2);
        public static final State SELECTED_CORRECT_TEXT = new State("SELECTED_CORRECT_TEXT", 3);
        public static final State SELECTED_CORRECT_WAVE = new State("SELECTED_CORRECT_WAVE", 4);
        public static final State SELECTED_INCORRECT = new State("SELECTED_INCORRECT", 5);
        public static final State CORRECT = new State("CORRECT", 6);
        public static final State DISABLED_TEXT = new State("DISABLED_TEXT", 7);
        public static final State DISABLED_WAVE = new State("DISABLED_WAVE", 8);

        private static final /* synthetic */ State[] $values() {
            return new State[]{NORMAL, SELECTED, SELECTED_PLAYING, SELECTED_CORRECT_TEXT, SELECTED_CORRECT_WAVE, SELECTED_INCORRECT, CORRECT, DISABLED_TEXT, DISABLED_WAVE};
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

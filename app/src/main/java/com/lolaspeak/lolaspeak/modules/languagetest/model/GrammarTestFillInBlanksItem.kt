package com.lolaspeak.lolaspeak.modules.languagetest.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTestFillInBlanksItem.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem;", "", "id", "", "text", "", "isBlank", "", "options", "", "state", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "<init>", "(ILjava/lang/String;ZLjava/util/List;Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;)V", "getId", "()I", "getText", "()Ljava/lang/String;", "()Z", "getOptions", "()Ljava/util/List;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTestFillInBlanksItem {
    private final int id;
    private final boolean isBlank;
    private final List<String> options;
    private final State state;
    private final String text;

    public static /* synthetic */ GrammarTestFillInBlanksItem copy$default(GrammarTestFillInBlanksItem grammarTestFillInBlanksItem, int i, String str, boolean z, List list, State state, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarTestFillInBlanksItem.id;
        }
        if ((i2 & 2) != 0) {
            str = grammarTestFillInBlanksItem.text;
        }
        if ((i2 & 4) != 0) {
            z = grammarTestFillInBlanksItem.isBlank;
        }
        if ((i2 & 8) != 0) {
            list = grammarTestFillInBlanksItem.options;
        }
        if ((i2 & 16) != 0) {
            state = grammarTestFillInBlanksItem.state;
        }
        State state2 = state;
        boolean z2 = z;
        return grammarTestFillInBlanksItem.copy(i, str, z2, list, state2);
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
    public final boolean getIsBlank() {
        return this.isBlank;
    }

    public final List<String> component4() {
        return this.options;
    }

    /* renamed from: component5, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final GrammarTestFillInBlanksItem copy(int id, String text, boolean isBlank, List<String> options, State state) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(state, "state");
        return new GrammarTestFillInBlanksItem(id, text, isBlank, options, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTestFillInBlanksItem)) {
            return false;
        }
        GrammarTestFillInBlanksItem grammarTestFillInBlanksItem = (GrammarTestFillInBlanksItem) other;
        return this.id == grammarTestFillInBlanksItem.id && Intrinsics.areEqual(this.text, grammarTestFillInBlanksItem.text) && this.isBlank == grammarTestFillInBlanksItem.isBlank && Intrinsics.areEqual(this.options, grammarTestFillInBlanksItem.options) && this.state == grammarTestFillInBlanksItem.state;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.isBlank)) * 31) + this.options.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "GrammarTestFillInBlanksItem(id=" + this.id + ", text=" + this.text + ", isBlank=" + this.isBlank + ", options=" + this.options + ", state=" + this.state + ")";
    }

    public GrammarTestFillInBlanksItem(int i, String text, boolean z, List<String> options, State state) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.text = text;
        this.isBlank = z;
        this.options = options;
        this.state = state;
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isBlank() {
        return this.isBlank;
    }

    public /* synthetic */ GrammarTestFillInBlanksItem(int i, String str, boolean z, List list, State state, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? State.NORMAL : state);
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final State getState() {
        return this.state;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GrammarTestFillInBlanksItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "ANSWERED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State NORMAL = new State("NORMAL", 0);
        public static final State ANSWERED = new State("ANSWERED", 1);

        private static final /* synthetic */ State[] $values() {
            return new State[]{NORMAL, ANSWERED};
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

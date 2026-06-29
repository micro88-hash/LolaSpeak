package com.lolaspeak.lolaspeak.modules.journeysectionslist.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsListItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001-BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "", "id", "", "name", "", "image", "position", "description", "totalLessons", "completedLessons", "state", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem$State;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IILcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem$State;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItem;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getImage", "getPosition", "getDescription", "getTotalLessons", "getCompletedLessons", "getState", "()Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem$State;", "setState", "(Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem$State;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySectionsListItem {
    private final int completedLessons;
    private final String description;
    private final int id;
    private final String image;
    private final String name;
    private final int position;
    private State state;
    private final int totalLessons;

    public static /* synthetic */ JourneySectionsListItem copy$default(JourneySectionsListItem journeySectionsListItem, int i, String str, String str2, int i2, String str3, int i3, int i4, State state, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = journeySectionsListItem.id;
        }
        if ((i5 & 2) != 0) {
            str = journeySectionsListItem.name;
        }
        if ((i5 & 4) != 0) {
            str2 = journeySectionsListItem.image;
        }
        if ((i5 & 8) != 0) {
            i2 = journeySectionsListItem.position;
        }
        if ((i5 & 16) != 0) {
            str3 = journeySectionsListItem.description;
        }
        if ((i5 & 32) != 0) {
            i3 = journeySectionsListItem.totalLessons;
        }
        if ((i5 & 64) != 0) {
            i4 = journeySectionsListItem.completedLessons;
        }
        if ((i5 & 128) != 0) {
            state = journeySectionsListItem.state;
        }
        int i6 = i4;
        State state2 = state;
        String str4 = str3;
        int i7 = i3;
        return journeySectionsListItem.copy(i, str, str2, i2, str4, i7, i6, state2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTotalLessons() {
        return this.totalLessons;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCompletedLessons() {
        return this.completedLessons;
    }

    /* renamed from: component8, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final JourneySectionsListItem copy(int id, String name, String image, int position, String description, int totalLessons, int completedLessons, State state) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(state, "state");
        return new JourneySectionsListItem(id, name, image, position, description, totalLessons, completedLessons, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySectionsListItem)) {
            return false;
        }
        JourneySectionsListItem journeySectionsListItem = (JourneySectionsListItem) other;
        return this.id == journeySectionsListItem.id && Intrinsics.areEqual(this.name, journeySectionsListItem.name) && Intrinsics.areEqual(this.image, journeySectionsListItem.image) && this.position == journeySectionsListItem.position && Intrinsics.areEqual(this.description, journeySectionsListItem.description) && this.totalLessons == journeySectionsListItem.totalLessons && this.completedLessons == journeySectionsListItem.completedLessons && this.state == journeySectionsListItem.state;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.image.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.totalLessons)) * 31) + Integer.hashCode(this.completedLessons)) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "JourneySectionsListItem(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", position=" + this.position + ", description=" + this.description + ", totalLessons=" + this.totalLessons + ", completedLessons=" + this.completedLessons + ", state=" + this.state + ")";
    }

    public JourneySectionsListItem(int i, String name, String image, int i2, String description, int i3, int i4, State state) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.name = name;
        this.image = image;
        this.position = i2;
        this.description = description;
        this.totalLessons = i3;
        this.completedLessons = i4;
        this.state = state;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getTotalLessons() {
        return this.totalLessons;
    }

    public final int getCompletedLessons() {
        return this.completedLessons;
    }

    public /* synthetic */ JourneySectionsListItem(int i, String str, String str2, int i2, String str3, int i3, int i4, State state, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, i2, str3, i3, i4, (i5 & 128) != 0 ? State.LOCKED : state);
    }

    public final State getState() {
        return this.state;
    }

    public final void setState(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public JourneySectionsListItem(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem r13) {
        /*
            r12 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r2 = r13.getId()
            int r0 = r13.getPosition()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Section "
            r1.<init>(r3)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = r13.getImage()
            java.lang.String r1 = ""
            if (r0 != 0) goto L26
            r4 = r1
            goto L27
        L26:
            r4 = r0
        L27:
            java.lang.String r0 = r13.getDescription()
            if (r0 != 0) goto L2f
            r6 = r1
            goto L30
        L2f:
            r6 = r0
        L30:
            int r5 = r13.getPosition()
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItemProgress r0 = r13.getProgress()
            int r7 = r0.getTotal()
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItemProgress r0 = r13.getProgress()
            int r8 = r0.getCompleted()
            r10 = 128(0x80, float:1.8E-43)
            r11 = 0
            r9 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItemProgress r12 = r13.getProgress()
            boolean r12 = r12.isCompleted()
            if (r12 == 0) goto L5a
            com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem$State r12 = com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem.State.COMPLETED
            r1.state = r12
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem.<init>(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem):void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: JourneySectionsListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem$State;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "CURRENT", "LOCKED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State COMPLETED = new State("COMPLETED", 0);
        public static final State CURRENT = new State("CURRENT", 1);
        public static final State LOCKED = new State("LOCKED", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{COMPLETED, CURRENT, LOCKED};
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

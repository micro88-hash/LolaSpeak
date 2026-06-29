package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgramItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "", "id", "", "description", "", "image", "goalsCount", "goalsPassed", "completed", "", "state", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItemState;", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIZLcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItemState;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramItem;Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItemState;)V", "getId", "()I", "getDescription", "()Ljava/lang/String;", "getImage", "getGoalsCount", "getGoalsPassed", "getCompleted", "()Z", "getState", "()Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItemState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingProgramItem {
    private final boolean completed;
    private final String description;
    private final int goalsCount;
    private final int goalsPassed;
    private final int id;
    private final String image;
    private final FreeSpeakingProgramItemState state;

    public static /* synthetic */ FreeSpeakingProgramItem copy$default(FreeSpeakingProgramItem freeSpeakingProgramItem, int i, String str, String str2, int i2, int i3, boolean z, FreeSpeakingProgramItemState freeSpeakingProgramItemState, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = freeSpeakingProgramItem.id;
        }
        if ((i4 & 2) != 0) {
            str = freeSpeakingProgramItem.description;
        }
        if ((i4 & 4) != 0) {
            str2 = freeSpeakingProgramItem.image;
        }
        if ((i4 & 8) != 0) {
            i2 = freeSpeakingProgramItem.goalsCount;
        }
        if ((i4 & 16) != 0) {
            i3 = freeSpeakingProgramItem.goalsPassed;
        }
        if ((i4 & 32) != 0) {
            z = freeSpeakingProgramItem.completed;
        }
        if ((i4 & 64) != 0) {
            freeSpeakingProgramItemState = freeSpeakingProgramItem.state;
        }
        boolean z2 = z;
        FreeSpeakingProgramItemState freeSpeakingProgramItemState2 = freeSpeakingProgramItemState;
        int i5 = i3;
        String str3 = str2;
        return freeSpeakingProgramItem.copy(i, str, str3, i2, i5, z2, freeSpeakingProgramItemState2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final int getGoalsCount() {
        return this.goalsCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component7, reason: from getter */
    public final FreeSpeakingProgramItemState getState() {
        return this.state;
    }

    public final FreeSpeakingProgramItem copy(int id, String description, String image, int goalsCount, int goalsPassed, boolean completed, FreeSpeakingProgramItemState state) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(state, "state");
        return new FreeSpeakingProgramItem(id, description, image, goalsCount, goalsPassed, completed, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingProgramItem)) {
            return false;
        }
        FreeSpeakingProgramItem freeSpeakingProgramItem = (FreeSpeakingProgramItem) other;
        return this.id == freeSpeakingProgramItem.id && Intrinsics.areEqual(this.description, freeSpeakingProgramItem.description) && Intrinsics.areEqual(this.image, freeSpeakingProgramItem.image) && this.goalsCount == freeSpeakingProgramItem.goalsCount && this.goalsPassed == freeSpeakingProgramItem.goalsPassed && this.completed == freeSpeakingProgramItem.completed && this.state == freeSpeakingProgramItem.state;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.description.hashCode()) * 31) + this.image.hashCode()) * 31) + Integer.hashCode(this.goalsCount)) * 31) + Integer.hashCode(this.goalsPassed)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "FreeSpeakingProgramItem(id=" + this.id + ", description=" + this.description + ", image=" + this.image + ", goalsCount=" + this.goalsCount + ", goalsPassed=" + this.goalsPassed + ", completed=" + this.completed + ", state=" + this.state + ")";
    }

    public FreeSpeakingProgramItem(int i, String description, String image, int i2, int i3, boolean z, FreeSpeakingProgramItemState state) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.description = description;
        this.image = image;
        this.goalsCount = i2;
        this.goalsPassed = i3;
        this.completed = z;
        this.state = state;
    }

    public final int getId() {
        return this.id;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getGoalsCount() {
        return this.goalsCount;
    }

    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final FreeSpeakingProgramItemState getState() {
        return this.state;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingProgramItem(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem r10, com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState r11) {
        /*
            r9 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r2 = r10.getId()
            java.lang.String r0 = r10.getDescription()
            java.lang.String r1 = ""
            if (r0 != 0) goto L18
            r3 = r1
            goto L19
        L18:
            r3 = r0
        L19:
            java.lang.String r0 = r10.getSmallImage()
            if (r0 != 0) goto L21
            r4 = r1
            goto L22
        L21:
            r4 = r0
        L22:
            int r5 = r10.getGoalsCount()
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r0 = r10.getProgress()
            r1 = 0
            if (r0 == 0) goto L33
            int r0 = r0.getGoalsPassed()
            r6 = r0
            goto L34
        L33:
            r6 = r1
        L34:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r10 = r10.getProgress()
            if (r10 == 0) goto L3e
            boolean r1 = r10.getCompleted()
        L3e:
            r8 = r11
            r7 = r1
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem, com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState):void");
    }
}

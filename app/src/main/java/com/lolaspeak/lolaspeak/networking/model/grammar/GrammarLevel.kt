package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarLevel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarLevel;", "", "id", "", "name", "", "total", "completed", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTopic;", "lastProgram", "<init>", "(ILjava/lang/String;IILjava/util/List;Ljava/lang/Integer;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getTotal", "getCompleted", "getData", "()Ljava/util/List;", "getLastProgram", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;IILjava/util/List;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarLevel;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarLevel {
    private final int completed;
    private final List<GrammarTopic> data;
    private final int id;

    @SerializedName("last_program")
    private final Integer lastProgram;
    private final String name;
    private final int total;

    public static /* synthetic */ GrammarLevel copy$default(GrammarLevel grammarLevel, int i, String str, int i2, int i3, List list, Integer num, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = grammarLevel.id;
        }
        if ((i4 & 2) != 0) {
            str = grammarLevel.name;
        }
        if ((i4 & 4) != 0) {
            i2 = grammarLevel.total;
        }
        if ((i4 & 8) != 0) {
            i3 = grammarLevel.completed;
        }
        if ((i4 & 16) != 0) {
            list = grammarLevel.data;
        }
        if ((i4 & 32) != 0) {
            num = grammarLevel.lastProgram;
        }
        List list2 = list;
        Integer num2 = num;
        return grammarLevel.copy(i, str, i2, i3, list2, num2);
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
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    public final List<GrammarTopic> component5() {
        return this.data;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getLastProgram() {
        return this.lastProgram;
    }

    public final GrammarLevel copy(int id, String name, int total, int completed, List<GrammarTopic> data, Integer lastProgram) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        return new GrammarLevel(id, name, total, completed, data, lastProgram);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarLevel)) {
            return false;
        }
        GrammarLevel grammarLevel = (GrammarLevel) other;
        return this.id == grammarLevel.id && Intrinsics.areEqual(this.name, grammarLevel.name) && this.total == grammarLevel.total && this.completed == grammarLevel.completed && Intrinsics.areEqual(this.data, grammarLevel.data) && Intrinsics.areEqual(this.lastProgram, grammarLevel.lastProgram);
    }

    public int hashCode() {
        int hashCode = ((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.completed)) * 31) + this.data.hashCode()) * 31;
        Integer num = this.lastProgram;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "GrammarLevel(id=" + this.id + ", name=" + this.name + ", total=" + this.total + ", completed=" + this.completed + ", data=" + this.data + ", lastProgram=" + this.lastProgram + ")";
    }

    public GrammarLevel(int i, String name, int i2, int i3, List<GrammarTopic> data, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.id = i;
        this.name = name;
        this.total = i2;
        this.completed = i3;
        this.data = data;
        this.lastProgram = num;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final List<GrammarTopic> getData() {
        return this.data;
    }

    public final Integer getLastProgram() {
        return this.lastProgram;
    }
}

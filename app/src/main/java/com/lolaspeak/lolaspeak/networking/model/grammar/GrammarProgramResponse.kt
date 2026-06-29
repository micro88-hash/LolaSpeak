package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarProgramResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarProgramResponse;", "", "lastLevel", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarLevel;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getLastLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarProgramResponse;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarProgramResponse {
    private final List<GrammarLevel> data;

    @SerializedName("last_level")
    private final Integer lastLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrammarProgramResponse copy$default(GrammarProgramResponse grammarProgramResponse, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = grammarProgramResponse.lastLevel;
        }
        if ((i & 2) != 0) {
            list = grammarProgramResponse.data;
        }
        return grammarProgramResponse.copy(num, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getLastLevel() {
        return this.lastLevel;
    }

    public final List<GrammarLevel> component2() {
        return this.data;
    }

    public final GrammarProgramResponse copy(Integer lastLevel, List<GrammarLevel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new GrammarProgramResponse(lastLevel, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarProgramResponse)) {
            return false;
        }
        GrammarProgramResponse grammarProgramResponse = (GrammarProgramResponse) other;
        return Intrinsics.areEqual(this.lastLevel, grammarProgramResponse.lastLevel) && Intrinsics.areEqual(this.data, grammarProgramResponse.data);
    }

    public int hashCode() {
        Integer num = this.lastLevel;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GrammarProgramResponse(lastLevel=" + this.lastLevel + ", data=" + this.data + ")";
    }

    public GrammarProgramResponse(Integer num, List<GrammarLevel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.lastLevel = num;
        this.data = data;
    }

    public final Integer getLastLevel() {
        return this.lastLevel;
    }

    public final List<GrammarLevel> getData() {
        return this.data;
    }
}

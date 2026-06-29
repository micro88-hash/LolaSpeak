package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePacksResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePacksResponse;", "", "phrasePacks", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "phrasesPacksCategories", "Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakPhrasesPacksCategory;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPhrasePacks", "()Ljava/util/List;", "getPhrasesPacksCategories", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhrasePacksResponse {

    @SerializedName("pronunciation")
    private final List<PhrasePack> phrasePacks;

    @SerializedName("phrases_packs_categories")
    private final List<SpeakPhrasesPacksCategory> phrasesPacksCategories;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhrasePacksResponse copy$default(PhrasePacksResponse phrasePacksResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = phrasePacksResponse.phrasePacks;
        }
        if ((i & 2) != 0) {
            list2 = phrasePacksResponse.phrasesPacksCategories;
        }
        return phrasePacksResponse.copy(list, list2);
    }

    public final List<PhrasePack> component1() {
        return this.phrasePacks;
    }

    public final List<SpeakPhrasesPacksCategory> component2() {
        return this.phrasesPacksCategories;
    }

    public final PhrasePacksResponse copy(List<PhrasePack> phrasePacks, List<SpeakPhrasesPacksCategory> phrasesPacksCategories) {
        Intrinsics.checkNotNullParameter(phrasePacks, "phrasePacks");
        Intrinsics.checkNotNullParameter(phrasesPacksCategories, "phrasesPacksCategories");
        return new PhrasePacksResponse(phrasePacks, phrasesPacksCategories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhrasePacksResponse)) {
            return false;
        }
        PhrasePacksResponse phrasePacksResponse = (PhrasePacksResponse) other;
        return Intrinsics.areEqual(this.phrasePacks, phrasePacksResponse.phrasePacks) && Intrinsics.areEqual(this.phrasesPacksCategories, phrasePacksResponse.phrasesPacksCategories);
    }

    public int hashCode() {
        return (this.phrasePacks.hashCode() * 31) + this.phrasesPacksCategories.hashCode();
    }

    public String toString() {
        return "PhrasePacksResponse(phrasePacks=" + this.phrasePacks + ", phrasesPacksCategories=" + this.phrasesPacksCategories + ")";
    }

    public PhrasePacksResponse(List<PhrasePack> phrasePacks, List<SpeakPhrasesPacksCategory> phrasesPacksCategories) {
        Intrinsics.checkNotNullParameter(phrasePacks, "phrasePacks");
        Intrinsics.checkNotNullParameter(phrasesPacksCategories, "phrasesPacksCategories");
        this.phrasePacks = phrasePacks;
        this.phrasesPacksCategories = phrasesPacksCategories;
    }

    public final List<PhrasePack> getPhrasePacks() {
        return this.phrasePacks;
    }

    public final List<SpeakPhrasesPacksCategory> getPhrasesPacksCategories() {
        return this.phrasesPacksCategories;
    }
}

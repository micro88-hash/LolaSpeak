package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionsDataResponse.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCollectionsDataResponse;", "", "categories", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCategory;", "userPacks", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCategories", "()Ljava/util/List;", "getUserPacks", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionsDataResponse {
    private final List<WordsCategory> categories;

    @SerializedName("user_categories")
    private final List<WordsUserPack> userPacks;

    public WordsCollectionsDataResponse(List<WordsCategory> categories, List<WordsUserPack> userPacks) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(userPacks, "userPacks");
        this.categories = categories;
        this.userPacks = userPacks;
    }

    public final List<WordsCategory> getCategories() {
        return this.categories;
    }

    public final List<WordsUserPack> getUserPacks() {
        return this.userPacks;
    }
}

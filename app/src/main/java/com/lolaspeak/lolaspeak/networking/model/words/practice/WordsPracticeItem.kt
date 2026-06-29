package com.lolaspeak.lolaspeak.networking.model.words.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItem;", "", "id", "", "type", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;)V", "getId", "()I", "getType", "()Ljava/lang/String;", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeItem {
    private final WordsPracticeItemData data;
    private final int id;
    private final String type;

    public static /* synthetic */ WordsPracticeItem copy$default(WordsPracticeItem wordsPracticeItem, int i, String str, WordsPracticeItemData wordsPracticeItemData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsPracticeItem.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsPracticeItem.type;
        }
        if ((i2 & 4) != 0) {
            wordsPracticeItemData = wordsPracticeItem.data;
        }
        return wordsPracticeItem.copy(i, str, wordsPracticeItemData);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final WordsPracticeItemData getData() {
        return this.data;
    }

    public final WordsPracticeItem copy(int id, String type, WordsPracticeItemData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new WordsPracticeItem(id, type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeItem)) {
            return false;
        }
        WordsPracticeItem wordsPracticeItem = (WordsPracticeItem) other;
        return this.id == wordsPracticeItem.id && Intrinsics.areEqual(this.type, wordsPracticeItem.type) && Intrinsics.areEqual(this.data, wordsPracticeItem.data);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31;
        WordsPracticeItemData wordsPracticeItemData = this.data;
        return hashCode + (wordsPracticeItemData == null ? 0 : wordsPracticeItemData.hashCode());
    }

    public String toString() {
        return "WordsPracticeItem(id=" + this.id + ", type=" + this.type + ", data=" + this.data + ")";
    }

    public WordsPracticeItem(int i, String type, WordsPracticeItemData wordsPracticeItemData) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i;
        this.type = type;
        this.data = wordsPracticeItemData;
    }

    public final int getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final WordsPracticeItemData getData() {
        return this.data;
    }
}

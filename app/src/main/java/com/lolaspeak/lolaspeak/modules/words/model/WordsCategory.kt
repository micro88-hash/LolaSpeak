package com.lolaspeak.lolaspeak.modules.words.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCategory.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "", "id", "", "title", "", "packs", "", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCategory;", "isSubscribed", "", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCategory;Z)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getPacks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsCategory {
    private final int id;
    private final List<WordsPack> packs;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WordsCategory copy$default(WordsCategory wordsCategory, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsCategory.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsCategory.title;
        }
        if ((i2 & 4) != 0) {
            list = wordsCategory.packs;
        }
        return wordsCategory.copy(i, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<WordsPack> component3() {
        return this.packs;
    }

    public final WordsCategory copy(int id, String title, List<WordsPack> packs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packs, "packs");
        return new WordsCategory(id, title, packs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsCategory)) {
            return false;
        }
        WordsCategory wordsCategory = (WordsCategory) other;
        return this.id == wordsCategory.id && Intrinsics.areEqual(this.title, wordsCategory.title) && Intrinsics.areEqual(this.packs, wordsCategory.packs);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.packs.hashCode();
    }

    public String toString() {
        return "WordsCategory(id=" + this.id + ", title=" + this.title + ", packs=" + this.packs + ")";
    }

    public WordsCategory(int i, String title, List<WordsPack> packs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.id = i;
        this.title = title;
        this.packs = packs;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<WordsPack> getPacks() {
        return this.packs;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordsCategory(com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getId()
            java.lang.String r1 = r7.getTitle()
            java.util.List r7 = r7.getPacks()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r7 = r7.iterator()
        L24:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r7.next()
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack r3 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack) r3
            com.lolaspeak.lolaspeak.modules.words.model.WordsPack r4 = new com.lolaspeak.lolaspeak.modules.words.model.WordsPack
            com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r5 = com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind.PACKS
            r4.<init>(r3, r8, r5)
            r2.add(r4)
            goto L24
        L3b:
            java.util.List r2 = (java.util.List) r2
            r6.<init>(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.model.WordsCategory.<init>(com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory, boolean):void");
    }
}

package com.lolaspeak.lolaspeak.modules.phrasepacklist.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003Js\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00062"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "", "id", "", "title", "", "cover", "categories", "", "level", "phrasesCount", "completedPhrasesCount", "available", "", "completed", "position", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IIZZI)V", "pack", "Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;I)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "getCategories", "()Ljava/util/List;", "getLevel", "getPhrasesCount", "getCompletedPhrasesCount", "getAvailable", "()Z", "getCompleted", "getPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhrasePackListItem {
    private final boolean available;
    private final List<Integer> categories;
    private final boolean completed;
    private final int completedPhrasesCount;
    private final String cover;
    private final int id;
    private final String level;
    private final int phrasesCount;
    private final int position;
    private final String title;

    public static /* synthetic */ PhrasePackListItem copy$default(PhrasePackListItem phrasePackListItem, int i, String str, String str2, List list, String str3, int i2, int i3, boolean z, boolean z2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = phrasePackListItem.id;
        }
        if ((i5 & 2) != 0) {
            str = phrasePackListItem.title;
        }
        if ((i5 & 4) != 0) {
            str2 = phrasePackListItem.cover;
        }
        if ((i5 & 8) != 0) {
            list = phrasePackListItem.categories;
        }
        if ((i5 & 16) != 0) {
            str3 = phrasePackListItem.level;
        }
        if ((i5 & 32) != 0) {
            i2 = phrasePackListItem.phrasesCount;
        }
        if ((i5 & 64) != 0) {
            i3 = phrasePackListItem.completedPhrasesCount;
        }
        if ((i5 & 128) != 0) {
            z = phrasePackListItem.available;
        }
        if ((i5 & 256) != 0) {
            z2 = phrasePackListItem.completed;
        }
        if ((i5 & 512) != 0) {
            i4 = phrasePackListItem.position;
        }
        boolean z3 = z2;
        int i6 = i4;
        int i7 = i3;
        boolean z4 = z;
        String str4 = str3;
        int i8 = i2;
        return phrasePackListItem.copy(i, str, str2, list, str4, i8, i7, z4, z3, i6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    public final List<Integer> component4() {
        return this.categories;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPhrasesCount() {
        return this.phrasesCount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getCompletedPhrasesCount() {
        return this.completedPhrasesCount;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public final PhrasePackListItem copy(int id, String title, String cover, List<Integer> categories, String level, int phrasesCount, int completedPhrasesCount, boolean available, boolean completed, int position) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(level, "level");
        return new PhrasePackListItem(id, title, cover, categories, level, phrasesCount, completedPhrasesCount, available, completed, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhrasePackListItem)) {
            return false;
        }
        PhrasePackListItem phrasePackListItem = (PhrasePackListItem) other;
        return this.id == phrasePackListItem.id && Intrinsics.areEqual(this.title, phrasePackListItem.title) && Intrinsics.areEqual(this.cover, phrasePackListItem.cover) && Intrinsics.areEqual(this.categories, phrasePackListItem.categories) && Intrinsics.areEqual(this.level, phrasePackListItem.level) && this.phrasesCount == phrasePackListItem.phrasesCount && this.completedPhrasesCount == phrasePackListItem.completedPhrasesCount && this.available == phrasePackListItem.available && this.completed == phrasePackListItem.completed && this.position == phrasePackListItem.position;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.categories.hashCode()) * 31) + this.level.hashCode()) * 31) + Integer.hashCode(this.phrasesCount)) * 31) + Integer.hashCode(this.completedPhrasesCount)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.completed)) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "PhrasePackListItem(id=" + this.id + ", title=" + this.title + ", cover=" + this.cover + ", categories=" + this.categories + ", level=" + this.level + ", phrasesCount=" + this.phrasesCount + ", completedPhrasesCount=" + this.completedPhrasesCount + ", available=" + this.available + ", completed=" + this.completed + ", position=" + this.position + ")";
    }

    public PhrasePackListItem(int i, String title, String cover, List<Integer> categories, String level, int i2, int i3, boolean z, boolean z2, int i4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(level, "level");
        this.id = i;
        this.title = title;
        this.cover = cover;
        this.categories = categories;
        this.level = level;
        this.phrasesCount = i2;
        this.completedPhrasesCount = i3;
        this.available = z;
        this.completed = z2;
        this.position = i4;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCover() {
        return this.cover;
    }

    public final List<Integer> getCategories() {
        return this.categories;
    }

    public final String getLevel() {
        return this.level;
    }

    public final int getPhrasesCount() {
        return this.phrasesCount;
    }

    public final int getCompletedPhrasesCount() {
        return this.completedPhrasesCount;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final int getPosition() {
        return this.position;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PhrasePackListItem(com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "pack"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r2 = r13.getId()
            java.lang.String r3 = r13.getTitle()
            java.lang.String r0 = r13.getCover()
            if (r0 != 0) goto L15
            java.lang.String r0 = ""
        L15:
            r4 = r0
            java.util.List r5 = r13.getCategories()
            java.lang.String r6 = r13.getLevel()
            int r7 = r13.getPhrasesCount()
            int r8 = r13.getCompletedPhrasesCount()
            boolean r9 = r13.getAvailable()
            boolean r10 = r13.getCompleted()
            r1 = r12
            r11 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack, int):void");
    }
}

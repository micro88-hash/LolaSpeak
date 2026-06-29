package com.lolaspeak.lolaspeak.modules.words.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: WordsPack.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0016¢\u0006\u0004\b\u0010\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b\u0010\u0010\u0019J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003Jm\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00102\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010#R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "", "id", "", "title", "", "cover", "emoji", "wordsTotal", "wordsCompleted", "wordsInProgress", "isAvailable", "", "englishLevel", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIZLjava/lang/String;Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsBuildInPack;", "isSubscribed", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsBuildInPack;ZLcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;)V", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsFavoritesPack;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsFavoritesPack;)V", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "getEmoji", "getWordsTotal", "getWordsCompleted", "getWordsInProgress", "()Z", "getEnglishLevel", "getWordsCollectionKind", "()Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPack {
    private final String cover;
    private final String emoji;
    private final String englishLevel;
    private final int id;
    private final boolean isAvailable;
    private final String title;
    private final WordsCollectionKind wordsCollectionKind;
    private final int wordsCompleted;
    private final int wordsInProgress;
    private final int wordsTotal;

    public static /* synthetic */ WordsPack copy$default(WordsPack wordsPack, int i, String str, String str2, String str3, int i2, int i3, int i4, boolean z, String str4, WordsCollectionKind wordsCollectionKind, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = wordsPack.id;
        }
        if ((i5 & 2) != 0) {
            str = wordsPack.title;
        }
        if ((i5 & 4) != 0) {
            str2 = wordsPack.cover;
        }
        if ((i5 & 8) != 0) {
            str3 = wordsPack.emoji;
        }
        if ((i5 & 16) != 0) {
            i2 = wordsPack.wordsTotal;
        }
        if ((i5 & 32) != 0) {
            i3 = wordsPack.wordsCompleted;
        }
        if ((i5 & 64) != 0) {
            i4 = wordsPack.wordsInProgress;
        }
        if ((i5 & 128) != 0) {
            z = wordsPack.isAvailable;
        }
        if ((i5 & 256) != 0) {
            str4 = wordsPack.englishLevel;
        }
        if ((i5 & 512) != 0) {
            wordsCollectionKind = wordsPack.wordsCollectionKind;
        }
        String str5 = str4;
        WordsCollectionKind wordsCollectionKind2 = wordsCollectionKind;
        int i6 = i4;
        boolean z2 = z;
        int i7 = i2;
        int i8 = i3;
        return wordsPack.copy(i, str, str2, str3, i7, i8, i6, z2, str5, wordsCollectionKind2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final WordsCollectionKind getWordsCollectionKind() {
        return this.wordsCollectionKind;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* renamed from: component5, reason: from getter */
    public final int getWordsTotal() {
        return this.wordsTotal;
    }

    /* renamed from: component6, reason: from getter */
    public final int getWordsCompleted() {
        return this.wordsCompleted;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWordsInProgress() {
        return this.wordsInProgress;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final WordsPack copy(int id, String title, String cover, String emoji, int wordsTotal, int wordsCompleted, int wordsInProgress, boolean isAvailable, String englishLevel, WordsCollectionKind wordsCollectionKind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        return new WordsPack(id, title, cover, emoji, wordsTotal, wordsCompleted, wordsInProgress, isAvailable, englishLevel, wordsCollectionKind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPack)) {
            return false;
        }
        WordsPack wordsPack = (WordsPack) other;
        return this.id == wordsPack.id && Intrinsics.areEqual(this.title, wordsPack.title) && Intrinsics.areEqual(this.cover, wordsPack.cover) && Intrinsics.areEqual(this.emoji, wordsPack.emoji) && this.wordsTotal == wordsPack.wordsTotal && this.wordsCompleted == wordsPack.wordsCompleted && this.wordsInProgress == wordsPack.wordsInProgress && this.isAvailable == wordsPack.isAvailable && Intrinsics.areEqual(this.englishLevel, wordsPack.englishLevel) && this.wordsCollectionKind == wordsPack.wordsCollectionKind;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.emoji.hashCode()) * 31) + Integer.hashCode(this.wordsTotal)) * 31) + Integer.hashCode(this.wordsCompleted)) * 31) + Integer.hashCode(this.wordsInProgress)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.englishLevel.hashCode()) * 31) + this.wordsCollectionKind.hashCode();
    }

    public String toString() {
        return "WordsPack(id=" + this.id + ", title=" + this.title + ", cover=" + this.cover + ", emoji=" + this.emoji + ", wordsTotal=" + this.wordsTotal + ", wordsCompleted=" + this.wordsCompleted + ", wordsInProgress=" + this.wordsInProgress + ", isAvailable=" + this.isAvailable + ", englishLevel=" + this.englishLevel + ", wordsCollectionKind=" + this.wordsCollectionKind + ")";
    }

    public WordsPack(int i, String title, String cover, String emoji, int i2, int i3, int i4, boolean z, String englishLevel, WordsCollectionKind wordsCollectionKind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        this.id = i;
        this.title = title;
        this.cover = cover;
        this.emoji = emoji;
        this.wordsTotal = i2;
        this.wordsCompleted = i3;
        this.wordsInProgress = i4;
        this.isAvailable = z;
        this.englishLevel = englishLevel;
        this.wordsCollectionKind = wordsCollectionKind;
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

    public final String getEmoji() {
        return this.emoji;
    }

    public final int getWordsTotal() {
        return this.wordsTotal;
    }

    public final int getWordsCompleted() {
        return this.wordsCompleted;
    }

    public final int getWordsInProgress() {
        return this.wordsInProgress;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final WordsCollectionKind getWordsCollectionKind() {
        return this.wordsCollectionKind;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordsPack(com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack r13, boolean r14, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r15) {
        /*
            r12 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "wordsCollectionKind"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            int r2 = r13.getId()
            java.lang.String r3 = r13.getTitle()
            java.lang.String r0 = r13.getCover()
            if (r0 != 0) goto L1a
            java.lang.String r0 = ""
        L1a:
            r4 = r0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r0 = r13.getProgress()
            int r6 = r0.getTotal()
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r0 = r13.getProgress()
            int r7 = r0.getCompleted()
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r0 = r13.getProgress()
            int r8 = r0.getInProgress()
            boolean r0 = r13.getAvailableForFree()
            if (r0 != 0) goto L3e
            if (r14 == 0) goto L3c
            goto L3e
        L3c:
            r14 = 0
            goto L3f
        L3e:
            r14 = 1
        L3f:
            r9 = r14
            java.lang.String r14 = r13.getEnglishLevel()
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            if (r14 == 0) goto L55
            int r14 = r14.length()
            if (r14 != 0) goto L4f
            goto L55
        L4f:
            java.lang.String r13 = r13.getEnglishLevel()
        L53:
            r10 = r13
            goto L58
        L55:
            java.lang.String r13 = "A1"
            goto L53
        L58:
            java.lang.String r5 = ""
            r1 = r12
            r11 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.model.WordsPack.<init>(com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack, boolean, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WordsPack(WordsFavoritesPack model) {
        this(Random.INSTANCE.nextInt(Integer.MIN_VALUE, 0), "", "", "", model.getProgress().getTotal(), model.getProgress().getCompleted(), model.getProgress().getInProgress(), true, "", WordsCollectionKind.FAVORITES);
        Intrinsics.checkNotNullParameter(model, "model");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordsPack(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack r13) {
        /*
            r12 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r2 = r13.getId()
            java.lang.String r3 = r13.getTitle()
            java.lang.String r0 = r13.getEmoji()
            if (r0 != 0) goto L15
            java.lang.String r0 = ""
        L15:
            r5 = r0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r0 = r13.getProgress()
            r1 = 0
            if (r0 == 0) goto L23
            int r0 = r0.getTotal()
            r6 = r0
            goto L24
        L23:
            r6 = r1
        L24:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r0 = r13.getProgress()
            if (r0 == 0) goto L30
            int r0 = r0.getCompleted()
            r7 = r0
            goto L31
        L30:
            r7 = r1
        L31:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress r13 = r13.getProgress()
            if (r13 == 0) goto L3b
            int r1 = r13.getInProgress()
        L3b:
            r8 = r1
            java.lang.String r10 = ""
            com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r11 = com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind.USER_PACKS
            java.lang.String r4 = ""
            r9 = 1
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.model.WordsPack.<init>(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack):void");
    }
}

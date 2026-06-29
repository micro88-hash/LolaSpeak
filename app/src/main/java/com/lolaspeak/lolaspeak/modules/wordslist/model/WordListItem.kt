package com.lolaspeak.lolaspeak.modules.wordslist.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordListItem.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0017B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0018\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0019B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u001a\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u001bJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\u008b\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\tHÆ\u0001J\u0013\u0010<\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010#R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010#\"\u0004\b*\u0010+R\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010#\"\u0004\b-\u0010+¨\u0006@"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "", "id", "", "text", "", "trainTotal", "mistakeTotal", "completed", "", "translation", "description", "voiceOver", "isAvailableForPractice", "translationsEnabled", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "isPlaying", "showTopLine", "<init>", "(ILjava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;ZZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;ZLcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;)V", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackItem;ZLcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;)V", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackItem;ZLcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;)V", "getId", "()I", "getText", "()Ljava/lang/String;", "getTrainTotal", "getMistakeTotal", "getCompleted", "()Z", "getTranslation", "getDescription", "getVoiceOver", "getTranslationsEnabled", "getWordsCollectionKind", "()Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "setPlaying", "(Z)V", "getShowTopLine", "setShowTopLine", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordListItem {
    private final boolean completed;
    private final String description;
    private final int id;
    private final boolean isAvailableForPractice;
    private boolean isPlaying;
    private final int mistakeTotal;
    private boolean showTopLine;
    private final String text;
    private final int trainTotal;
    private final String translation;
    private final boolean translationsEnabled;
    private final String voiceOver;
    private final WordsCollectionKind wordsCollectionKind;

    public static /* synthetic */ WordListItem copy$default(WordListItem wordListItem, int i, String str, int i2, int i3, boolean z, String str2, String str3, String str4, boolean z2, boolean z3, WordsCollectionKind wordsCollectionKind, boolean z4, boolean z5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = wordListItem.id;
        }
        return wordListItem.copy(i, (i4 & 2) != 0 ? wordListItem.text : str, (i4 & 4) != 0 ? wordListItem.trainTotal : i2, (i4 & 8) != 0 ? wordListItem.mistakeTotal : i3, (i4 & 16) != 0 ? wordListItem.completed : z, (i4 & 32) != 0 ? wordListItem.translation : str2, (i4 & 64) != 0 ? wordListItem.description : str3, (i4 & 128) != 0 ? wordListItem.voiceOver : str4, (i4 & 256) != 0 ? wordListItem.isAvailableForPractice : z2, (i4 & 512) != 0 ? wordListItem.translationsEnabled : z3, (i4 & 1024) != 0 ? wordListItem.wordsCollectionKind : wordsCollectionKind, (i4 & 2048) != 0 ? wordListItem.isPlaying : z4, (i4 & 4096) != 0 ? wordListItem.showTopLine : z5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    /* renamed from: component11, reason: from getter */
    public final WordsCollectionKind getWordsCollectionKind() {
        return this.wordsCollectionKind;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getShowTopLine() {
        return this.showTopLine;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTrainTotal() {
        return this.trainTotal;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsAvailableForPractice() {
        return this.isAvailableForPractice;
    }

    public final WordListItem copy(int id, String text, int trainTotal, int mistakeTotal, boolean completed, String translation, String description, String voiceOver, boolean isAvailableForPractice, boolean translationsEnabled, WordsCollectionKind wordsCollectionKind, boolean isPlaying, boolean showTopLine) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        return new WordListItem(id, text, trainTotal, mistakeTotal, completed, translation, description, voiceOver, isAvailableForPractice, translationsEnabled, wordsCollectionKind, isPlaying, showTopLine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordListItem)) {
            return false;
        }
        WordListItem wordListItem = (WordListItem) other;
        return this.id == wordListItem.id && Intrinsics.areEqual(this.text, wordListItem.text) && this.trainTotal == wordListItem.trainTotal && this.mistakeTotal == wordListItem.mistakeTotal && this.completed == wordListItem.completed && Intrinsics.areEqual(this.translation, wordListItem.translation) && Intrinsics.areEqual(this.description, wordListItem.description) && Intrinsics.areEqual(this.voiceOver, wordListItem.voiceOver) && this.isAvailableForPractice == wordListItem.isAvailableForPractice && this.translationsEnabled == wordListItem.translationsEnabled && this.wordsCollectionKind == wordListItem.wordsCollectionKind && this.isPlaying == wordListItem.isPlaying && this.showTopLine == wordListItem.showTopLine;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.trainTotal)) * 31) + Integer.hashCode(this.mistakeTotal)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.translation.hashCode()) * 31) + this.description.hashCode()) * 31) + this.voiceOver.hashCode()) * 31) + Boolean.hashCode(this.isAvailableForPractice)) * 31) + Boolean.hashCode(this.translationsEnabled)) * 31) + this.wordsCollectionKind.hashCode()) * 31) + Boolean.hashCode(this.isPlaying)) * 31) + Boolean.hashCode(this.showTopLine);
    }

    public String toString() {
        return "WordListItem(id=" + this.id + ", text=" + this.text + ", trainTotal=" + this.trainTotal + ", mistakeTotal=" + this.mistakeTotal + ", completed=" + this.completed + ", translation=" + this.translation + ", description=" + this.description + ", voiceOver=" + this.voiceOver + ", isAvailableForPractice=" + this.isAvailableForPractice + ", translationsEnabled=" + this.translationsEnabled + ", wordsCollectionKind=" + this.wordsCollectionKind + ", isPlaying=" + this.isPlaying + ", showTopLine=" + this.showTopLine + ")";
    }

    public WordListItem(int i, String text, int i2, int i3, boolean z, String translation, String description, String voiceOver, boolean z2, boolean z3, WordsCollectionKind wordsCollectionKind, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        this.id = i;
        this.text = text;
        this.trainTotal = i2;
        this.mistakeTotal = i3;
        this.completed = z;
        this.translation = translation;
        this.description = description;
        this.voiceOver = voiceOver;
        this.isAvailableForPractice = z2;
        this.translationsEnabled = z3;
        this.wordsCollectionKind = wordsCollectionKind;
        this.isPlaying = z4;
        this.showTopLine = z5;
    }

    public /* synthetic */ WordListItem(int i, String str, int i2, int i3, boolean z, String str2, String str3, String str4, boolean z2, boolean z3, WordsCollectionKind wordsCollectionKind, boolean z4, boolean z5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, i3, z, str2, str3, str4, z2, z3, wordsCollectionKind, (i4 & 2048) != 0 ? false : z4, (i4 & 4096) != 0 ? false : z5);
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTrainTotal() {
        return this.trainTotal;
    }

    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final boolean isAvailableForPractice() {
        return this.isAvailableForPractice;
    }

    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    public final WordsCollectionKind getWordsCollectionKind() {
        return this.wordsCollectionKind;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final void setPlaying(boolean z) {
        this.isPlaying = z;
    }

    public final boolean getShowTopLine() {
        return this.showTopLine;
    }

    public final void setShowTopLine(boolean z) {
        this.showTopLine = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordListItem(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem r23, boolean r24, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r25) {
        /*
            r22 = this;
            java.lang.String r0 = "model"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "wordsCollectionKind"
            r12 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r2 = r1.getId()
            java.lang.String r3 = r1.getWord()
            int r4 = r1.getTrainTotal()
            int r5 = r1.getMistakeTotal()
            boolean r6 = r1.getCompleted()
            java.lang.String r7 = r1.getTranslation()
            java.lang.String r0 = r1.getVoiceOver()
            java.lang.String r8 = ""
            if (r0 != 0) goto L30
            r9 = r8
            goto L31
        L30:
            r9 = r0
        L31:
            java.util.List r0 = r1.getDescription()
            if (r0 == 0) goto L54
            r13 = r0
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.lang.String r0 = "\n"
            r14 = r0
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r20 = 62
            r21 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            if (r0 != 0) goto L53
            goto L54
        L53:
            r8 = r0
        L54:
            r15 = 6144(0x1800, float:8.61E-42)
            r16 = 0
            r10 = 1
            r13 = 0
            r14 = 0
            r1 = r22
            r11 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem.<init>(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem, boolean, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordListItem(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem r23, boolean r24, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r25) {
        /*
            r22 = this;
            java.lang.String r0 = "model"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "wordsCollectionKind"
            r12 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            int r2 = r0.getId()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r3 = r0.getText()
            int r4 = r1.getTrainTotal()
            int r5 = r1.getMistakeTotal()
            boolean r6 = r1.getCompleted()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r7 = r0.getTranslation()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r0 = r0.getVoiceOver()
            java.lang.String r8 = ""
            if (r0 != 0) goto L40
            r9 = r8
            goto L41
        L40:
            r9 = r0
        L41:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.util.List r0 = r0.getDescription()
            if (r0 == 0) goto L68
            r13 = r0
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.lang.String r0 = "\n"
            r14 = r0
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r20 = 62
            r21 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            if (r0 != 0) goto L67
            goto L68
        L67:
            r8 = r0
        L68:
            r15 = 6144(0x1800, float:8.61E-42)
            r16 = 0
            r10 = 1
            r13 = 0
            r14 = 0
            r1 = r22
            r11 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem.<init>(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem, boolean, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordListItem(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem r23, boolean r24, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind r25) {
        /*
            r22 = this;
            java.lang.String r0 = "model"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "wordsCollectionKind"
            r12 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            int r2 = r0.getId()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r3 = r0.getText()
            int r4 = r1.getTrainTotal()
            int r5 = r1.getMistakeTotal()
            boolean r6 = r1.getCompleted()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r7 = r0.getTranslation()
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.lang.String r0 = r0.getVoiceOver()
            java.lang.String r8 = ""
            if (r0 != 0) goto L40
            r9 = r8
            goto L41
        L40:
            r9 = r0
        L41:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord r0 = r1.getWord()
            java.util.List r0 = r0.getDescription()
            if (r0 == 0) goto L68
            r13 = r0
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.lang.String r0 = "\n"
            r14 = r0
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r20 = 62
            r21 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            if (r0 != 0) goto L67
            goto L68
        L67:
            r8 = r0
        L68:
            boolean r10 = r1.isAvailableForPractice()
            r15 = 6144(0x1800, float:8.61E-42)
            r16 = 0
            r13 = 0
            r14 = 0
            r1 = r22
            r11 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem.<init>(com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem, boolean, com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind):void");
    }
}

package com.lolaspeak.lolaspeak.modules.favoritesadd.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SentenceToWordsItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001J\u0013\u00100\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "", "id", "", "favorites", "", "word", "", "lemmaBase", "lemmaType", "transcription", "translation", "voiceOver", "description", "positionInData", "isAdded", "<init>", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem;I)V", "getId", "()I", "getFavorites", "()Z", "getWord", "()Ljava/lang/String;", "getLemmaBase", "getLemmaType", "getTranscription", "getTranslation", "getVoiceOver", "getDescription", "getPositionInData", "setAdded", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SentenceToWordsItem {
    private final String description;
    private final boolean favorites;
    private final int id;
    private boolean isAdded;
    private final String lemmaBase;
    private final String lemmaType;
    private final int positionInData;
    private final String transcription;
    private final String translation;
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ SentenceToWordsItem copy$default(SentenceToWordsItem sentenceToWordsItem, int i, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sentenceToWordsItem.id;
        }
        if ((i3 & 2) != 0) {
            z = sentenceToWordsItem.favorites;
        }
        if ((i3 & 4) != 0) {
            str = sentenceToWordsItem.word;
        }
        if ((i3 & 8) != 0) {
            str2 = sentenceToWordsItem.lemmaBase;
        }
        if ((i3 & 16) != 0) {
            str3 = sentenceToWordsItem.lemmaType;
        }
        if ((i3 & 32) != 0) {
            str4 = sentenceToWordsItem.transcription;
        }
        if ((i3 & 64) != 0) {
            str5 = sentenceToWordsItem.translation;
        }
        if ((i3 & 128) != 0) {
            str6 = sentenceToWordsItem.voiceOver;
        }
        if ((i3 & 256) != 0) {
            str7 = sentenceToWordsItem.description;
        }
        if ((i3 & 512) != 0) {
            i2 = sentenceToWordsItem.positionInData;
        }
        if ((i3 & 1024) != 0) {
            z2 = sentenceToWordsItem.isAdded;
        }
        int i4 = i2;
        boolean z3 = z2;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        String str13 = str;
        return sentenceToWordsItem.copy(i, z, str13, str2, str12, str10, str11, str8, str9, i4, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getPositionInData() {
        return this.positionInData;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsAdded() {
        return this.isAdded;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFavorites() {
        return this.favorites;
    }

    /* renamed from: component3, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLemmaBase() {
        return this.lemmaBase;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLemmaType() {
        return this.lemmaType;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    /* renamed from: component9, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final SentenceToWordsItem copy(int id, boolean favorites, String word, String lemmaBase, String lemmaType, String transcription, String translation, String voiceOver, String description, int positionInData, boolean isAdded) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(lemmaBase, "lemmaBase");
        Intrinsics.checkNotNullParameter(lemmaType, "lemmaType");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(description, "description");
        return new SentenceToWordsItem(id, favorites, word, lemmaBase, lemmaType, transcription, translation, voiceOver, description, positionInData, isAdded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentenceToWordsItem)) {
            return false;
        }
        SentenceToWordsItem sentenceToWordsItem = (SentenceToWordsItem) other;
        return this.id == sentenceToWordsItem.id && this.favorites == sentenceToWordsItem.favorites && Intrinsics.areEqual(this.word, sentenceToWordsItem.word) && Intrinsics.areEqual(this.lemmaBase, sentenceToWordsItem.lemmaBase) && Intrinsics.areEqual(this.lemmaType, sentenceToWordsItem.lemmaType) && Intrinsics.areEqual(this.transcription, sentenceToWordsItem.transcription) && Intrinsics.areEqual(this.translation, sentenceToWordsItem.translation) && Intrinsics.areEqual(this.voiceOver, sentenceToWordsItem.voiceOver) && Intrinsics.areEqual(this.description, sentenceToWordsItem.description) && this.positionInData == sentenceToWordsItem.positionInData && this.isAdded == sentenceToWordsItem.isAdded;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.favorites)) * 31) + this.word.hashCode()) * 31) + this.lemmaBase.hashCode()) * 31) + this.lemmaType.hashCode()) * 31) + this.transcription.hashCode()) * 31) + this.translation.hashCode()) * 31) + this.voiceOver.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.positionInData)) * 31) + Boolean.hashCode(this.isAdded);
    }

    public String toString() {
        return "SentenceToWordsItem(id=" + this.id + ", favorites=" + this.favorites + ", word=" + this.word + ", lemmaBase=" + this.lemmaBase + ", lemmaType=" + this.lemmaType + ", transcription=" + this.transcription + ", translation=" + this.translation + ", voiceOver=" + this.voiceOver + ", description=" + this.description + ", positionInData=" + this.positionInData + ", isAdded=" + this.isAdded + ")";
    }

    public SentenceToWordsItem(int i, boolean z, String word, String lemmaBase, String lemmaType, String transcription, String translation, String voiceOver, String description, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(lemmaBase, "lemmaBase");
        Intrinsics.checkNotNullParameter(lemmaType, "lemmaType");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(voiceOver, "voiceOver");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = i;
        this.favorites = z;
        this.word = word;
        this.lemmaBase = lemmaBase;
        this.lemmaType = lemmaType;
        this.transcription = transcription;
        this.translation = translation;
        this.voiceOver = voiceOver;
        this.description = description;
        this.positionInData = i2;
        this.isAdded = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getFavorites() {
        return this.favorites;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getLemmaBase() {
        return this.lemmaBase;
    }

    public final String getLemmaType() {
        return this.lemmaType;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getPositionInData() {
        return this.positionInData;
    }

    public final boolean isAdded() {
        return this.isAdded;
    }

    public final void setAdded(boolean z) {
        this.isAdded = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SentenceToWordsItem(com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem r20, int r21) {
        /*
            r19 = this;
            java.lang.String r0 = "model"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem$Lemma r0 = r1.getLemma()
            if (r0 == 0) goto L18
            java.lang.Integer r0 = r0.getId()
            if (r0 == 0) goto L18
            int r0 = r0.intValue()
            goto L1c
        L18:
            int r0 = r1.getId()
        L1c:
            r2 = r0
            boolean r3 = r1.getFavorites()
            java.lang.String r4 = r1.getWord()
            com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem$Lemma r0 = r1.getLemma()
            java.lang.String r5 = ""
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getBase()
            if (r0 != 0) goto L34
        L33:
            r0 = r5
        L34:
            com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem$Lemma r6 = r1.getLemma()
            if (r6 == 0) goto L40
            java.lang.String r6 = r6.getType()
            if (r6 != 0) goto L41
        L40:
            r6 = r5
        L41:
            java.lang.String r7 = r1.getTranscription()
            if (r7 != 0) goto L48
            r7 = r5
        L48:
            java.lang.String r8 = r1.getTranslation()
            if (r8 != 0) goto L4f
            r8 = r5
        L4f:
            java.lang.String r9 = r1.getVoiceOver()
            if (r9 != 0) goto L56
            r9 = r5
        L56:
            java.util.List r1 = r1.getDescription()
            if (r1 == 0) goto L77
            r10 = r1
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.String r1 = "\n"
            r11 = r1
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r17 = 62
            r18 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            if (r1 != 0) goto L75
            goto L77
        L75:
            r10 = r1
            goto L78
        L77:
            r10 = r5
        L78:
            r12 = 0
            r1 = r19
            r11 = r21
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem.<init>(com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem, int):void");
    }
}

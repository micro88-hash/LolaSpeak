package com.lolaspeak.lolaspeak.modules.wordstolearn.model;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: WordsToLearnItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "", "id", "", "word", "", "translation", "audio", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;", "showTranslation", "", "(Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;Z)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getTranslation", "getAudio", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsToLearnItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String audio;
    private final int id;
    private final String translation;
    private final String word;

    public static /* synthetic */ WordsToLearnItem copy$default(WordsToLearnItem wordsToLearnItem, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsToLearnItem.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsToLearnItem.word;
        }
        if ((i2 & 4) != 0) {
            str2 = wordsToLearnItem.translation;
        }
        if ((i2 & 8) != 0) {
            str3 = wordsToLearnItem.audio;
        }
        return wordsToLearnItem.copy(i, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    public final WordsToLearnItem copy(int id, String word, String translation, String audio) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(audio, "audio");
        return new WordsToLearnItem(id, word, translation, audio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsToLearnItem)) {
            return false;
        }
        WordsToLearnItem wordsToLearnItem = (WordsToLearnItem) other;
        return this.id == wordsToLearnItem.id && Intrinsics.areEqual(this.word, wordsToLearnItem.word) && Intrinsics.areEqual(this.translation, wordsToLearnItem.translation) && Intrinsics.areEqual(this.audio, wordsToLearnItem.audio);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + this.translation.hashCode()) * 31) + this.audio.hashCode();
    }

    public String toString() {
        return "WordsToLearnItem(id=" + this.id + ", word=" + this.word + ", translation=" + this.translation + ", audio=" + this.audio + ")";
    }

    public WordsToLearnItem(int i, String word, String translation, String audio) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.id = i;
        this.word = word;
        this.translation = translation;
        this.audio = audio;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getAudio() {
        return this.audio;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordsToLearnItem(com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r0 = r13.getId()
            java.lang.String r1 = r13.getWord()
            java.lang.String r2 = ""
            if (r14 == 0) goto L16
            java.lang.String r14 = r13.getTranslation()
            goto L33
        L16:
            java.util.List r14 = r13.getDescription()
            if (r14 == 0) goto L32
            r3 = r14
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.String r14 = "\n"
            r4 = r14
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 62
            r11 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r14 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r14 != 0) goto L33
        L32:
            r14 = r2
        L33:
            java.lang.String r13 = r13.getVoiceOver()
            if (r13 != 0) goto L3a
            goto L3b
        L3a:
            r2 = r13
        L3b:
            r12.<init>(r0, r1, r14, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem.<init>(com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem, boolean):void");
    }

    /* compiled from: WordsToLearnItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem$Companion;", "", "<init>", "()V", "createEmptyModel", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WordsToLearnItem createEmptyModel() {
            return new WordsToLearnItem(Random.INSTANCE.nextInt(Integer.MIN_VALUE, 0), "", "", "");
        }
    }
}

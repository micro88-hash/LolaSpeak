package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "", "id", "", "kind", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind;", "data", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;", "translationsEnabled", "", "<init>", "(ILcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind;Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;Z)V", "getId", "()I", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemKind;", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;", "getTranslationsEnabled", "()Z", "getContentString", "", "recognizedText", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeItem {
    private final WordsPracticeItemData data;
    private final int id;
    private final WordsPracticeItemKind kind;
    private final boolean translationsEnabled;

    /* compiled from: WordsPracticeItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsPracticeItemKind.values().length];
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_SINGLE_CHOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsPracticeItemKind.FILL_IN_BLANKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_PUZZLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_PUZZLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_PAIRS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_PAIRS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WordsPracticeItemKind.READ_SPEAK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_SPEAK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ WordsPracticeItem copy$default(WordsPracticeItem wordsPracticeItem, int i, WordsPracticeItemKind wordsPracticeItemKind, WordsPracticeItemData wordsPracticeItemData, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsPracticeItem.id;
        }
        if ((i2 & 2) != 0) {
            wordsPracticeItemKind = wordsPracticeItem.kind;
        }
        if ((i2 & 4) != 0) {
            wordsPracticeItemData = wordsPracticeItem.data;
        }
        if ((i2 & 8) != 0) {
            z = wordsPracticeItem.translationsEnabled;
        }
        return wordsPracticeItem.copy(i, wordsPracticeItemKind, wordsPracticeItemData, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final WordsPracticeItemKind getKind() {
        return this.kind;
    }

    /* renamed from: component3, reason: from getter */
    public final WordsPracticeItemData getData() {
        return this.data;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    public final WordsPracticeItem copy(int id, WordsPracticeItemKind kind, WordsPracticeItemData data, boolean translationsEnabled) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(data, "data");
        return new WordsPracticeItem(id, kind, data, translationsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeItem)) {
            return false;
        }
        WordsPracticeItem wordsPracticeItem = (WordsPracticeItem) other;
        return this.id == wordsPracticeItem.id && this.kind == wordsPracticeItem.kind && Intrinsics.areEqual(this.data, wordsPracticeItem.data) && this.translationsEnabled == wordsPracticeItem.translationsEnabled;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.kind.hashCode()) * 31) + this.data.hashCode()) * 31) + Boolean.hashCode(this.translationsEnabled);
    }

    public String toString() {
        return "WordsPracticeItem(id=" + this.id + ", kind=" + this.kind + ", data=" + this.data + ", translationsEnabled=" + this.translationsEnabled + ")";
    }

    public WordsPracticeItem(int i, WordsPracticeItemKind kind, WordsPracticeItemData data, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(data, "data");
        this.id = i;
        this.kind = kind;
        this.data = data;
        this.translationsEnabled = z;
    }

    public final int getId() {
        return this.id;
    }

    public final WordsPracticeItemKind getKind() {
        return this.kind;
    }

    public final WordsPracticeItemData getData() {
        return this.data;
    }

    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    public final String getContentString(String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        switch (WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()]) {
            case 1:
                return "options: " + CollectionsKt.joinToString$default(this.data.getOptions(), ", ", null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$0;
                        contentString$lambda$0 = WordsPracticeItem.getContentString$lambda$0((WordsPracticeItemOption) obj);
                        return contentString$lambda$0;
                    }
                }, 30, null);
            case 2:
                return "options: " + CollectionsKt.joinToString$default(this.data.getOptions(), ", ", null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$1;
                        contentString$lambda$1 = WordsPracticeItem.getContentString$lambda$1((WordsPracticeItemOption) obj);
                        return contentString$lambda$1;
                    }
                }, 30, null);
            case 3:
                return "sentence: " + this.data.getSentence() + ", options: " + CollectionsKt.joinToString$default(this.data.getOptions(), ", ", null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$2;
                        contentString$lambda$2 = WordsPracticeItem.getContentString$lambda$2((WordsPracticeItemOption) obj);
                        return contentString$lambda$2;
                    }
                }, 30, null);
            case 4:
                return "correct: " + this.data.getSentence() + ", options: " + CollectionsKt.joinToString$default(this.data.getOptions(), ", ", null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$3;
                        contentString$lambda$3 = WordsPracticeItem.getContentString$lambda$3((WordsPracticeItemOption) obj);
                        return contentString$lambda$3;
                    }
                }, 30, null);
            case 5:
                return "exercise: " + this.data.getTranslation() + ", correct: " + this.data.getSentence() + ", options: " + CollectionsKt.joinToString$default(this.data.getOptions(), ", ", null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$4;
                        contentString$lambda$4 = WordsPracticeItem.getContentString$lambda$4((WordsPracticeItemOption) obj);
                        return contentString$lambda$4;
                    }
                }, 30, null);
            case 6:
            case 7:
                return "options: " + CollectionsKt.joinToString$default(this.data.getOptions(), r10, null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$5;
                        contentString$lambda$5 = WordsPracticeItem.getContentString$lambda$5((WordsPracticeItemOption) obj);
                        return contentString$lambda$5;
                    }
                }, 30, null) + ", translations: " + CollectionsKt.joinToString$default(this.data.getOptions(), r10, null, null, 0, null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence contentString$lambda$6;
                        contentString$lambda$6 = WordsPracticeItem.getContentString$lambda$6((WordsPracticeItemOption) obj);
                        return contentString$lambda$6;
                    }
                }, 30, null);
            case 8:
                return "text: " + this.data.getSentence() + ", translation: " + this.data.getTranslation() + ", recognized: " + recognizedText;
            case 9:
                return "text: " + this.data.getWord() + ", translation: " + this.data.getTranslation() + ", recognized: " + recognizedText;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$0(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$1(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$2(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$3(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$4(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$5(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getContentString$lambda$6(WordsPracticeItemOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String translation = it.getTranslation();
        return translation != null ? translation : "";
    }
}

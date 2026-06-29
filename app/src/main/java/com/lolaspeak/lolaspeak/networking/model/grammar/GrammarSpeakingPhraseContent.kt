package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingPhraseContent.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContent;", "", "englishSentence", "", "textLocalized", "textSource", "textToShow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnglishSentence", "()Ljava/lang/String;", "getTextLocalized", "getTextSource", "getTextToShow", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingPhraseContent {

    @SerializedName("english_sentence")
    private final String englishSentence;

    @SerializedName("text_localized")
    private final String textLocalized;

    @SerializedName("text_source")
    private final String textSource;

    @SerializedName("text_to_show")
    private final String textToShow;

    public static /* synthetic */ GrammarSpeakingPhraseContent copy$default(GrammarSpeakingPhraseContent grammarSpeakingPhraseContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grammarSpeakingPhraseContent.englishSentence;
        }
        if ((i & 2) != 0) {
            str2 = grammarSpeakingPhraseContent.textLocalized;
        }
        if ((i & 4) != 0) {
            str3 = grammarSpeakingPhraseContent.textSource;
        }
        if ((i & 8) != 0) {
            str4 = grammarSpeakingPhraseContent.textToShow;
        }
        return grammarSpeakingPhraseContent.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEnglishSentence() {
        return this.englishSentence;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTextLocalized() {
        return this.textLocalized;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTextSource() {
        return this.textSource;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTextToShow() {
        return this.textToShow;
    }

    public final GrammarSpeakingPhraseContent copy(String englishSentence, String textLocalized, String textSource, String textToShow) {
        Intrinsics.checkNotNullParameter(englishSentence, "englishSentence");
        Intrinsics.checkNotNullParameter(textLocalized, "textLocalized");
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(textToShow, "textToShow");
        return new GrammarSpeakingPhraseContent(englishSentence, textLocalized, textSource, textToShow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingPhraseContent)) {
            return false;
        }
        GrammarSpeakingPhraseContent grammarSpeakingPhraseContent = (GrammarSpeakingPhraseContent) other;
        return Intrinsics.areEqual(this.englishSentence, grammarSpeakingPhraseContent.englishSentence) && Intrinsics.areEqual(this.textLocalized, grammarSpeakingPhraseContent.textLocalized) && Intrinsics.areEqual(this.textSource, grammarSpeakingPhraseContent.textSource) && Intrinsics.areEqual(this.textToShow, grammarSpeakingPhraseContent.textToShow);
    }

    public int hashCode() {
        return (((((this.englishSentence.hashCode() * 31) + this.textLocalized.hashCode()) * 31) + this.textSource.hashCode()) * 31) + this.textToShow.hashCode();
    }

    public String toString() {
        return "GrammarSpeakingPhraseContent(englishSentence=" + this.englishSentence + ", textLocalized=" + this.textLocalized + ", textSource=" + this.textSource + ", textToShow=" + this.textToShow + ")";
    }

    public GrammarSpeakingPhraseContent(String englishSentence, String textLocalized, String textSource, String textToShow) {
        Intrinsics.checkNotNullParameter(englishSentence, "englishSentence");
        Intrinsics.checkNotNullParameter(textLocalized, "textLocalized");
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(textToShow, "textToShow");
        this.englishSentence = englishSentence;
        this.textLocalized = textLocalized;
        this.textSource = textSource;
        this.textToShow = textToShow;
    }

    public final String getEnglishSentence() {
        return this.englishSentence;
    }

    public final String getTextLocalized() {
        return this.textLocalized;
    }

    public final String getTextSource() {
        return this.textSource;
    }

    public final String getTextToShow() {
        return this.textToShow;
    }
}

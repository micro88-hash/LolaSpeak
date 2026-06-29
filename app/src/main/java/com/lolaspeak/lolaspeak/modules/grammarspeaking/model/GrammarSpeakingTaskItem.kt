package com.lolaspeak.lolaspeak.modules.grammarspeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingTaskItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "", "id", "", "targetSentence", "", "textLocalized", "textSource", "textToShow", "correct", "", "recognizedText", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;)V", "getId", "()I", "getTargetSentence", "()Ljava/lang/String;", "getTextLocalized", "getTextSource", "getTextToShow", "getCorrect", "()Z", "getRecognizedText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingTaskItem {
    private final boolean correct;
    private final int id;
    private final String recognizedText;
    private final String targetSentence;
    private final String textLocalized;
    private final String textSource;
    private final String textToShow;

    public static /* synthetic */ GrammarSpeakingTaskItem copy$default(GrammarSpeakingTaskItem grammarSpeakingTaskItem, int i, String str, String str2, String str3, String str4, boolean z, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarSpeakingTaskItem.id;
        }
        if ((i2 & 2) != 0) {
            str = grammarSpeakingTaskItem.targetSentence;
        }
        if ((i2 & 4) != 0) {
            str2 = grammarSpeakingTaskItem.textLocalized;
        }
        if ((i2 & 8) != 0) {
            str3 = grammarSpeakingTaskItem.textSource;
        }
        if ((i2 & 16) != 0) {
            str4 = grammarSpeakingTaskItem.textToShow;
        }
        if ((i2 & 32) != 0) {
            z = grammarSpeakingTaskItem.correct;
        }
        if ((i2 & 64) != 0) {
            str5 = grammarSpeakingTaskItem.recognizedText;
        }
        boolean z2 = z;
        String str6 = str5;
        String str7 = str4;
        String str8 = str2;
        return grammarSpeakingTaskItem.copy(i, str, str8, str3, str7, z2, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTargetSentence() {
        return this.targetSentence;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTextLocalized() {
        return this.textLocalized;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTextSource() {
        return this.textSource;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTextToShow() {
        return this.textToShow;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCorrect() {
        return this.correct;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRecognizedText() {
        return this.recognizedText;
    }

    public final GrammarSpeakingTaskItem copy(int id, String targetSentence, String textLocalized, String textSource, String textToShow, boolean correct, String recognizedText) {
        Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
        Intrinsics.checkNotNullParameter(textLocalized, "textLocalized");
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(textToShow, "textToShow");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        return new GrammarSpeakingTaskItem(id, targetSentence, textLocalized, textSource, textToShow, correct, recognizedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingTaskItem)) {
            return false;
        }
        GrammarSpeakingTaskItem grammarSpeakingTaskItem = (GrammarSpeakingTaskItem) other;
        return this.id == grammarSpeakingTaskItem.id && Intrinsics.areEqual(this.targetSentence, grammarSpeakingTaskItem.targetSentence) && Intrinsics.areEqual(this.textLocalized, grammarSpeakingTaskItem.textLocalized) && Intrinsics.areEqual(this.textSource, grammarSpeakingTaskItem.textSource) && Intrinsics.areEqual(this.textToShow, grammarSpeakingTaskItem.textToShow) && this.correct == grammarSpeakingTaskItem.correct && Intrinsics.areEqual(this.recognizedText, grammarSpeakingTaskItem.recognizedText);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.targetSentence.hashCode()) * 31) + this.textLocalized.hashCode()) * 31) + this.textSource.hashCode()) * 31) + this.textToShow.hashCode()) * 31) + Boolean.hashCode(this.correct)) * 31) + this.recognizedText.hashCode();
    }

    public String toString() {
        return "GrammarSpeakingTaskItem(id=" + this.id + ", targetSentence=" + this.targetSentence + ", textLocalized=" + this.textLocalized + ", textSource=" + this.textSource + ", textToShow=" + this.textToShow + ", correct=" + this.correct + ", recognizedText=" + this.recognizedText + ")";
    }

    public GrammarSpeakingTaskItem(int i, String targetSentence, String textLocalized, String textSource, String textToShow, boolean z, String recognizedText) {
        Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
        Intrinsics.checkNotNullParameter(textLocalized, "textLocalized");
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(textToShow, "textToShow");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        this.id = i;
        this.targetSentence = targetSentence;
        this.textLocalized = textLocalized;
        this.textSource = textSource;
        this.textToShow = textToShow;
        this.correct = z;
        this.recognizedText = recognizedText;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTargetSentence() {
        return this.targetSentence;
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

    public final boolean getCorrect() {
        return this.correct;
    }

    public final String getRecognizedText() {
        return this.recognizedText;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GrammarSpeakingTaskItem(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase r10) {
        /*
            r9 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r2 = r10.getId()
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContent r0 = r10.getContent()
            java.lang.String r3 = r0.getEnglishSentence()
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContent r0 = r10.getContent()
            java.lang.String r4 = r0.getTextLocalized()
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContent r0 = r10.getContent()
            java.lang.String r5 = r0.getTextSource()
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContent r0 = r10.getContent()
            java.lang.String r6 = r0.getTextToShow()
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseProgress r0 = r10.getProgress()
            r1 = 0
            if (r0 == 0) goto L39
            int r0 = r0.getQuality()
            r7 = 100
            if (r0 != r7) goto L39
            r1 = 1
        L39:
            r7 = r1
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseProgress r10 = r10.getProgress()
            if (r10 == 0) goto L46
            java.lang.String r10 = r10.getRecognizedText()
            if (r10 != 0) goto L48
        L46:
            java.lang.String r10 = ""
        L48:
            r1 = r9
            r8 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem.<init>(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase):void");
    }
}

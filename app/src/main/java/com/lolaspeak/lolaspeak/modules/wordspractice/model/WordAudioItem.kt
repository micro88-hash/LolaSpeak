package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordAudioItem.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordAudioItem;", "", "audio", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "option", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;)V", "getAudio", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordAudioItem {
    private final String audio;
    private final String text;

    public static /* synthetic */ WordAudioItem copy$default(WordAudioItem wordAudioItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wordAudioItem.audio;
        }
        if ((i & 2) != 0) {
            str2 = wordAudioItem.text;
        }
        return wordAudioItem.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final WordAudioItem copy(String audio, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new WordAudioItem(audio, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordAudioItem)) {
            return false;
        }
        WordAudioItem wordAudioItem = (WordAudioItem) other;
        return Intrinsics.areEqual(this.audio, wordAudioItem.audio) && Intrinsics.areEqual(this.text, wordAudioItem.text);
    }

    public int hashCode() {
        String str = this.audio;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "WordAudioItem(audio=" + this.audio + ", text=" + this.text + ")";
    }

    public WordAudioItem(String str, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.audio = str;
        this.text = text;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getText() {
        return this.text;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WordAudioItem(WordsPracticeItemOption option) {
        this(option.getAudio(), option.getWord());
        Intrinsics.checkNotNullParameter(option, "option");
    }
}

package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTestItemOption.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemOption;", "", "id", "", "text", "emoji", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getText", "getEmoji", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTestItemOption {
    private final String emoji;
    private final String id;
    private final String text;

    public static /* synthetic */ GrammarTestItemOption copy$default(GrammarTestItemOption grammarTestItemOption, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grammarTestItemOption.id;
        }
        if ((i & 2) != 0) {
            str2 = grammarTestItemOption.text;
        }
        if ((i & 4) != 0) {
            str3 = grammarTestItemOption.emoji;
        }
        return grammarTestItemOption.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    public final GrammarTestItemOption copy(String id, String text, String emoji) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return new GrammarTestItemOption(id, text, emoji);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTestItemOption)) {
            return false;
        }
        GrammarTestItemOption grammarTestItemOption = (GrammarTestItemOption) other;
        return Intrinsics.areEqual(this.id, grammarTestItemOption.id) && Intrinsics.areEqual(this.text, grammarTestItemOption.text) && Intrinsics.areEqual(this.emoji, grammarTestItemOption.emoji);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.text.hashCode()) * 31;
        String str = this.emoji;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GrammarTestItemOption(id=" + this.id + ", text=" + this.text + ", emoji=" + this.emoji + ")";
    }

    public GrammarTestItemOption(String id, String text, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.text = text;
        this.emoji = str;
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final String getEmoji() {
        return this.emoji;
    }
}

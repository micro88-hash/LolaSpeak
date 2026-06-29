package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakPhrasesPacksCategory.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/SpeakPhrasesPacksCategory;", "", "id", "", "title", "", "cover", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SpeakPhrasesPacksCategory {
    private final String cover;
    private final int id;
    private final String title;

    public static /* synthetic */ SpeakPhrasesPacksCategory copy$default(SpeakPhrasesPacksCategory speakPhrasesPacksCategory, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = speakPhrasesPacksCategory.id;
        }
        if ((i2 & 2) != 0) {
            str = speakPhrasesPacksCategory.title;
        }
        if ((i2 & 4) != 0) {
            str2 = speakPhrasesPacksCategory.cover;
        }
        return speakPhrasesPacksCategory.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    public final SpeakPhrasesPacksCategory copy(int id, String title, String cover) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new SpeakPhrasesPacksCategory(id, title, cover);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakPhrasesPacksCategory)) {
            return false;
        }
        SpeakPhrasesPacksCategory speakPhrasesPacksCategory = (SpeakPhrasesPacksCategory) other;
        return this.id == speakPhrasesPacksCategory.id && Intrinsics.areEqual(this.title, speakPhrasesPacksCategory.title) && Intrinsics.areEqual(this.cover, speakPhrasesPacksCategory.cover);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.cover;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SpeakPhrasesPacksCategory(id=" + this.id + ", title=" + this.title + ", cover=" + this.cover + ")";
    }

    public SpeakPhrasesPacksCategory(int i, String title, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i;
        this.title = title;
        this.cover = str;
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
}
